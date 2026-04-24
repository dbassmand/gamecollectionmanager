package com.gcm.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gcm.model.Collection;
import com.gcm.service.CollectionGameService;
import com.gcm.service.CollectionService;

@Controller
public class CollectionViewController {
	
	private final CollectionService collectionService;
	private final CollectionGameService collectionGameService;
	
	public CollectionViewController(CollectionService collectionService,CollectionGameService collectionGameService) {
		this.collectionService = collectionService;
		this.collectionGameService = collectionGameService;
	}
	
	@GetMapping("collections/view")
	public String viewCollections(Model model) {
		model.addAttribute("collections", collectionService.getAllCollections());
		
		return "collections";
	}
	
	@GetMapping("/collections/{id}/view")
	public String viewCollection(@PathVariable Long id, Model model) {
		
		model.addAttribute("games", collectionGameService.getGamesFromCollection(id));
		
		model.addAttribute("collectionId", id);
		
		return "collection";
	}
	
	@PostMapping("/collections/{collectionId}/remove/{gameId}")
	public String removeGame(@PathVariable Long collectionId, @PathVariable Long gameId) {
		
		collectionGameService.removeGameFromCollection(collectionId, gameId);
		
		return "redirect:/collections/" + collectionId + "/view";
		
	}
	
	@PostMapping("/collections/add")
	public String addCollection(@ModelAttribute Collection collection,
	                           RedirectAttributes redirectAttributes) {

	    try {
	        collectionService.createCollection(collection);
	        redirectAttributes.addFlashAttribute("success", "Colección creada correctamente");
	    } catch (RuntimeException e) {
	        redirectAttributes.addFlashAttribute("error", e.getMessage());
	    }

	    return "redirect:/collections/view";
	}

}
