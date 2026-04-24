package com.gcm.repository;

import com.gcm.model.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.gcm.model.CollectionGame;

public interface CollectionGameRepository extends JpaRepository<CollectionGame, Long>{
	
	List<CollectionGame> findByCollectionId(Long collectionId);
	
	boolean existsByCollectionIdAndGameId(Long collectionId, Long gameId);
	
	void deleteByCollectionIdAndGameId(Long collectionId, Long gameId);
	
	@Query("SELECT cg.collection FROM CollectionGame cg WHERE cg.game.id = :gameId")
	List<Collection> findCollectionsByGameId(@Param("gameId") Long gameId);

}
