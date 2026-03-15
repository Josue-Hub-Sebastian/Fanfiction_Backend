package com.fanfiction.searchservice.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class SearchResponseDTO {
    private String id;
    private String title;
    private String description;
    private String authorUsername;
    private List<String> genres;
    private List<String> tags;
    private String status;
    private int views;
    private int likes;
    private LocalDateTime createdAt;
}