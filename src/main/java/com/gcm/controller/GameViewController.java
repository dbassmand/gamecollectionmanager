package com.gcm.controller;

import java.util.Collections;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gcm.dto.GameDetailDTO;
import com.gcm.model.Game;
import com.gcm.service.CollectionGameService;
import com.gcm.service.CollectionService;
import com.gcm.service.GameService;

@Controller
public class GameViewController {
	
	private final GameService gameService;
	private final CollectionGameService collectionGameService;
	private final CollectionService collectionService;
	
	public GameViewController(GameService gameService, CollectionGameService collectionGameService,CollectionService collectionService) {
		this.gameService = gameService;
		this.collectionGameService = collectionGameService;
		this.collectionService = collectionService;
	}

	@GetMapping("/games/view")
	public String searchGames(@RequestParam(required = false) String query,
	                         Model model) {

	    if (query != null) {
	        model.addAttribute("results", gameService.searchGames(query));
	    }

	    model.addAttribute("collections", collectionService.getAllCollections());

	    return "games";
	}
	
	@PostMapping("/games/add")
	public String addGame(@ModelAttribute Game game,
	                      @RequestParam Long collectionId,
	                      @RequestParam(required = false) String query,
	                      RedirectAttributes redirectAttributes) {

	    Game savedGame = gameService.saveGame(game);

	    boolean added = collectionGameService.addGameToCollection(collectionId, savedGame.getId());

	    if (!added) {
	        redirectAttributes.addFlashAttribute("error", "El juego ya está en la colección");
	    } else {
	        redirectAttributes.addFlashAttribute("success", "Juego añadido correctamente");
	    }

	    return "redirect:/games/view?query=" + (query != null ? query : "");
	}
	
	@GetMapping("/games/{id}")
	public String viewGame(@PathVariable Long id, Model model) {

	    Game game = gameService.getGameById(id);

	    GameDetailDTO detail = gameService.getGameDetail(game.getRawgId());

	    model.addAttribute("game", detail);
	    model.addAttribute("collections", collectionService.getAllCollections());
	    model.addAttribute(
	    	    "collectionsWithGame",
	    	    collectionGameService.getCollectionsByGameId(game.getId())
	    	);

	    return "game-detail";
	}
	
	@GetMapping("/games/rawg/{rawgId}")
	public String viewRawgGame(@PathVariable Long rawgId, Model model) {

	    GameDetailDTO detail = gameService.getGameDetail(rawgId);

	    model.addAttribute("game", detail);

	    model.addAttribute("collections", collectionService.getAllCollections());
	    
	    model.addAttribute("collectionsWithGame", Collections.emptyList());
	    
	    return "game-detail";
	}
	
}
