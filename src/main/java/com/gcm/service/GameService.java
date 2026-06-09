package com.gcm.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;


import com.gcm.client.RawgApiClient;
import com.gcm.dto.GameDetailDTO;
import com.gcm.dto.GameSearchResultDTO;
import com.gcm.dto.RawgGameDTO;
import com.gcm.dto.RawgSearchResponseDTO;
import com.gcm.model.Game;
import com.gcm.repository.GameRepository;


@Service
public class GameService {
	
	private final RawgApiClient rawgApiClient;	
	private final GameRepository gameRepository;
	
	public GameService(RawgApiClient rawgApiClient, GameRepository gameRepository) {
		this.rawgApiClient = rawgApiClient;
		this.gameRepository = gameRepository;
	}
	
	public List<Game> getAllGames(){
		return gameRepository.findAll();
	}
	
	public List<GameSearchResultDTO> searchGames(String query){
		
		RawgSearchResponseDTO response = rawgApiClient.searchGames(query);
		
		return response.getResults().stream().map(this::mapToSearchResult).collect(Collectors.toList());
	}
	
	private GameSearchResultDTO mapToSearchResult(RawgGameDTO rawgGame) {

        GameSearchResultDTO dto = new GameSearchResultDTO();

        dto.setRawgId(rawgGame.getId());
        dto.setName(rawgGame.getName());
        dto.setSlug(rawgGame.getSlug());
        dto.setReleaseDate(rawgGame.getReleaseDate());
        dto.setRating(rawgGame.getRating());
        dto.setBackgroundImage(rawgGame.getBackgroundImage());

        if (rawgGame.getPlatforms() != null) {
        	dto.setPlatforms(
        		    rawgGame.getPlatforms()
        		            .stream()
        		            .map(wrapper -> wrapper.getPlatform())
        		            .map(platform -> platform.getName())
        		            .collect(Collectors.toList())
        		);
        }
		
		return dto;
	}
	
	public Game saveGame(Game game) {


	    Optional<Game> existing = gameRepository.findByRawgId(game.getRawgId());

	    if (existing.isPresent()) {
	        return existing.get();
	    }

	    return gameRepository.save(game);
	}
	
	public Game saveGame(GameSearchResultDTO dto) {

	    Optional<Game> existing = gameRepository.findByRawgId(dto.getRawgId());

	    if (existing.isPresent()) {
	        return existing.get();
	    }

	    Game game = new Game();
	    game.setRawgId(dto.getRawgId());
	    game.setName(dto.getName());
	    game.setSlug(dto.getSlug());
	    game.setReleaseDate(dto.getReleaseDate());
	    game.setRating(dto.getRating());
	    game.setBackgroundImage(dto.getBackgroundImage());

	    return gameRepository.save(game);
	}
	
	public Game getGameById(Long id) {
	    return gameRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Game not found"));
	}

	@SuppressWarnings("unchecked")
	public GameDetailDTO getGameDetail(Long rawgId) {

	    Map<String, Object> response = rawgApiClient.getGameDetail(rawgId);

	    GameDetailDTO dto = new GameDetailDTO();

	    dto.setId(((Number) response.get("id")).longValue());
	    dto.setName((String) response.get("name"));
	    dto.setDescription((String) response.get("description"));
	    dto.setBackgroundImage((String) response.get("background_image"));
	    dto.setReleased((String) response.get("released"));
	    dto.setRating(response.get("rating") != null ? ((Number) response.get("rating")).doubleValue() : 0);
	    dto.setMetacritic(response.get("metacritic") != null ? ((Number) response.get("metacritic")).intValue() : null);
	    
	    // developers

	    List<Map<String, Object>> developers =(List<Map<String, Object>>) response.get("developers");

	    if (developers != null) {
	    	dto.setDevelopers(developers.stream()
	                      .map(dev -> (String) dev.get("name"))
	                      .toList()
	        );
	    }
	    
	    dto.setSlug((String) response.get("slug"));

	    // genres
	    List<Map<String, Object>> genres = (List<Map<String, Object>>) response.get("genres");
	    if (genres != null) {
	        dto.setGenres(genres.stream()
	                .map(g -> (String) g.get("name"))
	                .toList());
	    }

	    // platforms
	    List<Map<String, Object>> platforms = (List<Map<String, Object>>) response.get("platforms");
	    if (platforms != null) {
	        dto.setPlatforms(platforms.stream()
	                .map(p -> (Map<String, Object>) p.get("platform"))
	                .map(p -> (String) p.get("name"))
	                .toList());
	    }

	    // publishers
	    List<Map<String, Object>> publishers = (List<Map<String, Object>>) response.get("publishers");
	    if (publishers != null) {
	        dto.setPublishers(publishers.stream()
	                .map(p -> (String) p.get("name"))
	                .toList());
	    }
	    
	    //Clasificacion Edades

	    Map<String, Object> esrb =
	            (Map<String, Object>) response.get("esrb_rating");

	    if (esrb != null) {
	        dto.setEsrbRating((String) esrb.get("name"));
	    }
	    
	    //Sitio web oficial
	    dto.setWebsite((String) response.get("website"));

	    // tags
	    List<Map<String, Object>> tags = (List<Map<String, Object>>) response.get("tags");
	    if (tags != null) {
	        dto.setTags(tags.stream()
	                .map(t -> (String) t.get("name"))
	                .limit(8)
	                .toList());
	    }
	    
	    //screenshots
	    List<Map<String, Object>> screenshots = rawgApiClient.getGameScreenshots(rawgId);

	    if(screenshots != null) {
	    dto.setScreenshots(
	        screenshots.stream()
	            .map(s -> (String) s.get("image"))
	            .toList());
	    }

	    return dto;
	}
	
	public List<Game> getLatestGames(){
		return gameRepository.findTop3ByOrderByCreatedAtDesc();
	}
	
	public List<GameSearchResultDTO> getHotGames() {

		RawgSearchResponseDTO response =
	            rawgApiClient.getHotGames();

	    return response.getResults()
	            .stream()
	            .map(this::mapToSearchResult)
	            .toList();
	}
	
	public List<GameSearchResultDTO> getDiscoverGames() {

	    RawgSearchResponseDTO response =
	            rawgApiClient.getDiscoverGames();

	    return response.getResults()
	            .stream()
	            .map(this::mapToSearchResult)
	            .toList();
	}
	
}
