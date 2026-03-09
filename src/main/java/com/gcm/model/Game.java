package com.gcm.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "games")
public class Game {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique= true)
	private Long rawgId;
	
	@Column(nullable = false)
	private String name;
	
	private String slug;
	
	private LocalDate releaseDate;
	
	private Double rating;
	
	private String backgroundImage;
	
	@Lob
	@Column(columnDefinition = "TEXT")
	private String description;
	
	private LocalDateTime createdAt;

}
