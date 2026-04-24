package com.gcm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gcm.model.Collection;

public interface CollectionRepository extends JpaRepository<Collection, Long>{
	
	Optional<Collection> findByName(String name);

}
