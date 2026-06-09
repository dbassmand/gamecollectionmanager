package com.gcm.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.gcm.model.Collection;
import com.gcm.repository.CollectionRepository;


@Service
public class CollectionService {
	
	private final CollectionRepository collectionRepository;
	
	public CollectionService(CollectionRepository collectionRepository) {
		this.collectionRepository = collectionRepository;
	}
	
	public Collection createCollection(Collection collection) {

	    Optional<Collection> existing = collectionRepository.findByName(collection.getName());

	    if (existing.isPresent()) {
	        throw new RuntimeException("Ya existe una colección con ese nombre");
	    }

	    return collectionRepository.save(collection);
	}
	
	public List<Collection> getAllCollections(){
		return collectionRepository.findAll();
	}
	
	public void deleteCollection(Long id) {
		collectionRepository.deleteById(id);
	}
	
	public Collection getCollectionById(Long id) {

	    return collectionRepository
	            .findById(id)
	            .orElseThrow();
	}

}
