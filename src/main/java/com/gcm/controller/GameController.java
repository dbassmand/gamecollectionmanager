package com.gcm.controller;

import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.gcm.dto.GameSearchResultDTO;
import com.gcm.model.Game;
import com.gcm.service.GameService;

@RestController
public class GameController {
	
	private final GameService gameService;

	
	public GameController(GameService gameService) {
		this.gameService=gameService;

	}
	
	@GetMapping("/games/search")
	public List<GameSearchResultDTO>  searchGames(@RequestParam String query) {
		return gameService.searchGames(query);
	}
	
	@PostMapping("/games")
	public Game saveGame(@RequestBody GameSearchResultDTO dto) {

	    return gameService.saveGame(dto);
	}
		
}
