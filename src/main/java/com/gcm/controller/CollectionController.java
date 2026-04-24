package com.gcm.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.gcm.model.Collection;
import com.gcm.model.Game;
import com.gcm.service.CollectionGameService;
import com.gcm.service.CollectionService;

@RestController
public class CollectionController {

	private final CollectionService collectionService;
	private final CollectionGameService collectionGameService;
	
	public CollectionController(CollectionService collectionService, CollectionGameService collectionGameService) {
		 this.collectionService = collectionService;
		 this.collectionGameService = collectionGameService;
	}
	
	@PostMapping("/collections")
	public Collection createCollection(@RequestBody Collection collection) {
		
		return collectionService.createCollection(collection);
	}
	
	@PostMapping("/collections/{collectionId}/games/{gameId}")
	public void addGameToCollection(@PathVariable Long collectionId, @PathVariable Long gameId) {
		
		collectionGameService.addGameToCollection(collectionId, gameId);
	}
	
	@GetMapping("/collections/{collectionId}/games")
	public List<Game> getGamesFromCollection(@PathVariable Long collectionId) {

	    return collectionGameService.getGamesFromCollection(collectionId);
	}
	
	@GetMapping("/collections")
	public List<Collection> getAllCollections(){
		return collectionService.getAllCollections();
	}
	
}
