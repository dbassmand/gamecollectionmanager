package com.gcm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gcm.model.Game;

public interface GameRepository extends JpaRepository<Game, Long>{
	
	Optional<Game> findByRawgId(long rawgId);

}
