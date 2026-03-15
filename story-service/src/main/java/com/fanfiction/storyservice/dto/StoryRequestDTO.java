package com.fanfiction.storyservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.List;

@Data
public class StoryRequestDTO {

    @NotBlank(message = "Título requerido")
    private String title;

    @NotBlank(message = "Descripción requerida")
    private String description;

    private String coverUrl;
    private List<String> genres;
    private List<String> tags;
    private String status = "ONGOING";
    private String language = "ES";
    private Long authorId;
    private String authorUsername;
    private boolean published = false;
}

