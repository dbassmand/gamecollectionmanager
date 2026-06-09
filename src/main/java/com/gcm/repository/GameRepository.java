package com.gcm.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gcm.model.Game;

public interface GameRepository extends JpaRepository<Game, Long>{
	
	Optional<Game> findByRawgId(long rawgId);
	
	List<Game> findTop3ByOrderByCreatedAtDesc();

}
