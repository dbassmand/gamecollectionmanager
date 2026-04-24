package com.gcm.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gcm.model.Collection;
import com.gcm.model.CollectionGame;
import com.gcm.model.Game;
import com.gcm.repository.CollectionGameRepository;
import com.gcm.repository.CollectionRepository;
import com.gcm.repository.GameRepository;

@Service
public class CollectionGameService {
	
	private final CollectionGameRepository collectionGameRepository;
	private final CollectionRepository collectionRepository;
	private final GameRepository gameRepository;
	
	public CollectionGameService(CollectionGameRepository collectionGameRepository,
			CollectionRepository collectionRepository, GameRepository gameRepository) {
		this.collectionGameRepository = collectionGameRepository;
		this.collectionRepository = collectionRepository;
		this.gameRepository = gameRepository;
	}
	
	@Transactional
	public boolean addGameToCollection(Long collectionId, long gameId) {

	    if (collectionGameRepository.existsByCollectionIdAndGameId(collectionId, gameId)) {
	        return false;
	    }

	    try {
	        Collection collection = collectionRepository.findById(collectionId)
	                .orElseThrow(() -> new RuntimeException("Collection Not Found"));

	        Game game = gameRepository.findById(gameId)
	                .orElseThrow(() -> new RuntimeException("Game not found"));

	        CollectionGame collectionGame = new CollectionGame();
	        collectionGame.setCollection(collection);
	        collectionGame.setGame(game);

	        collectionGameRepository.save(collectionGame);

	        return true;

	    } catch (Exception e) {
	        // fallback por si la BD lanza unique constraint
	        return false;
	    }
	}

	public List<Game> getGamesFromCollection(Long collectionId) {

	    return collectionGameRepository.findByCollectionId(collectionId)
	            .stream()
	            .map(CollectionGame::getGame)
	            .toList();
	}
	
	@Transactional
	public void removeGameFromCollection(Long collectionId, Long gameId) {
		
		collectionGameRepository.deleteByCollectionIdAndGameId(collectionId, gameId);
	}
	
	public List<Long> getGameRawgIdsByCollection(Long collection){
		
		return collectionGameRepository.findByCollectionId(collection)
				.stream()
				.map(cg -> cg.getGame().getRawgId())
				.toList();
	}
	
	public List<Collection> getCollectionsByGameId(Long gameId) {
	    return collectionGameRepository.findCollectionsByGameId(gameId);
	}
}
