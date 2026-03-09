package com.gcm.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RawgGameDTO {
	
	private Long id;
	
	private String name;
	
	private String slug;
	
	@JsonProperty("released")
	private LocalDate releaseDate;
	
	private Double rating;
	
	@JsonProperty("background_image")
	private String backgroundImage;
	
	private List<RawgPlatformWrapperDTO> platforms;

}
