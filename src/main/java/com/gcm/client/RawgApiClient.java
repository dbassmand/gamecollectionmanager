package com.gcm.client;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import com.gcm.dto.RawgSearchResponseDTO;

@Component
public class RawgApiClient {
	
	private final RestClient restClient;
	
	LocalDate endDate = LocalDate.now();
	LocalDate startDate = endDate.minusMonths(12);
	
	@Value("${rawg.api.key}")
	private String apiKey;
	
	public RawgApiClient() {
		this.restClient = RestClient.create("https://api.rawg.io/api/");
	}
	
	public RawgSearchResponseDTO  searchGames(String query) {
		
		return restClient.get().uri(uriBuilder -> uriBuilder
										.path("games")
										.queryParam("search", query)
										.queryParam("key", apiKey)
										.build())
									.retrieve()
									.body(RawgSearchResponseDTO .class);
	}
	
	@SuppressWarnings("unchecked")
	public Map<String, Object> getGameDetail(Long rawgId) {

	    return restClient.get()
	            .uri(uriBuilder -> uriBuilder
	                    .path("games/{id}")
	                    .queryParam("key", apiKey)
	                    .build(rawgId))
	            .retrieve()
	            .body(Map.class);
	}
	
	@SuppressWarnings("unchecked")
	public List<Map<String, Object>> getGameScreenshots(Long rawgId) {

	    String url = "https://api.rawg.io/api/games/" + rawgId + "/screenshots?key=" + apiKey;

	    RestTemplate restTemplate = new RestTemplate();

	    Map<String, Object> response = restTemplate.getForObject(url, Map.class);

	    return (List<Map<String, Object>>) response.get("results");
	}
	
	public RawgSearchResponseDTO getHotGames() {
		
		return restClient.get().uri(uriBuilder -> uriBuilder.path("games")
															.queryParam("dates", startDate + "," + endDate)
															.queryParam("ordering", "-added")
															.queryParam("page_size", 3)
															.queryParam("key", apiKey)
													.build())
												.retrieve()
												.body(RawgSearchResponseDTO.class);
	}
	
	public RawgSearchResponseDTO getDiscoverGames() {

	    Random random = new Random();

	    int page = random.nextInt(50) + 1;

	    return restClient.get().uri(uriBuilder -> uriBuilder.path("games")
										                    .queryParam("ordering", "-rating") //para mantener algo de calidad en los resultados
										                    .queryParam("page", page)
										                    .queryParam("page_size", 3)
										                    .queryParam("key", apiKey)
										                    .build())
										            .retrieve()
										            .body(RawgSearchResponseDTO.class);
	}

}
