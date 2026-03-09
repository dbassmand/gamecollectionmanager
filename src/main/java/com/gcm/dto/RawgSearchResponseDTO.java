package com.gcm.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RawgSearchResponseDTO {
	
	private int count;
	
	private List<RawgGameDTO> results;

}
