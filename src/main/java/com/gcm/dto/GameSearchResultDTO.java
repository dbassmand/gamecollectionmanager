package com.gcm.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GameSearchResultDTO {

    private Long rawgId;

    private String name;

    private String slug;

    private LocalDate releaseDate;

    private Double rating;

    private String backgroundImage;

    private List<String> platforms;

}