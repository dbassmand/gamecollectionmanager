package com.gcm.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gcm.client.RawgApiClient;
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
	
	public Game saveGame(GameSearchResultDTO dto) {

	    return gameRepository.findByRawgId(dto.getRawgId())
	            .orElseGet(() -> {

	                Game game = new Game();
	                game.setRawgId(dto.getRawgId());
	                game.setName(dto.getName());
	                game.setSlug(dto.getSlug());
	                game.setReleaseDate(dto.getReleaseDate());
	                game.setRating(dto.getRating());
	                game.setBackgroundImage(dto.getBackgroundImage());

	                return gameRepository.save(game);
	            });
	}
	
	

}
