package com.gcm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.gcm.service.CollectionService;
import com.gcm.service.GameService;

import org.springframework.ui.Model;

@Controller
public class HomeController {
	
	private final GameService gameService;
	private final CollectionService collectionService;
	
	public HomeController (GameService gameService, CollectionService collectionService) {
		this.gameService = gameService;
		this.collectionService = collectionService;
	}

    @GetMapping("/")
    public String home(Model model) {
    	
    	model.addAttribute("totalGames", gameService.getAllGames().size());
    	model.addAttribute("totalCollections", collectionService.getAllCollections().size());
    	model.addAttribute("hotGames", gameService.getHotGames());
    	model.addAttribute("discoverGames", gameService.getDiscoverGames());
    	
        return "home";
    }
}
