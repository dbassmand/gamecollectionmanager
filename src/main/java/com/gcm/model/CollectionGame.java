package com.gcm.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "collection_games", uniqueConstraints = @UniqueConstraint(columnNames = {"collection_id", "game_id"}))
public class CollectionGame {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "collection_id", nullable= false)
	private Collection collection;
	
	@ManyToOne
	@JoinColumn(name = "game_id", nullable= false)
	private Game game;

}
