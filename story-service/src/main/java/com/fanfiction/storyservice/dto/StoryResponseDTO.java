package com.fanfiction.storyservice.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class StoryResponseDTO {
    private String id;
    private Long authorId;
    private String authorUsername;
    private String title;
    private String description;
    private String coverUrl;
    private List<String> genres;
    private List<String> tags;
    private String status;
    private int views;
    private int likes;
    private boolean published;
    private LocalDateTime createdAt;
}