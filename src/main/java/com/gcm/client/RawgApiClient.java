package com.gcm.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.gcm.dto.RawgSearchResponseDTO;

@Component
public class RawgApiClient {
	
	private final RestClient restClient;
	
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

}
