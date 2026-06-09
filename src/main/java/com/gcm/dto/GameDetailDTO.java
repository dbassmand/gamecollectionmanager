package com.gcm.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GameDetailDTO {

    private Long id;
    private String name;
    private String description;
    private String backgroundImage;
    private String released;
    private double rating;
    private String slug;
    private Integer metacritic;
    private String esrbRating;
    private String website;

    // listas útiles
    private List<String> genres;
    private List<String> platforms;
    private List<String> screenshots;
    private List<String> publishers;
    private List<String> developers;

    // opcional interesante
    private List<String> tags;

 
}