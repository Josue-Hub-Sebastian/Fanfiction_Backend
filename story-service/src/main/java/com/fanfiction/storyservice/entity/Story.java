package com.fanfiction.storyservice.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Document(collection = "stories")
public class Story {

    @Id
    private String id;

    private Long authorId;
    private String authorUsername;
    private String title;
    private String description;
    private String coverUrl;

    private List<String> genres;
    private List<String> tags;

    private String status; // ONGOING, COMPLETED, PAUSED : PARA DARLE ESTADOS PE
    private String language;

    private int views = 0;
    private int likes = 0;

    private boolean published = false;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // funciona :v
    @org.springframework.data.annotation.CreatedDate
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
}