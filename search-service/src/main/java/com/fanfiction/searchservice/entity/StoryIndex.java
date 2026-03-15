package com.fanfiction.searchservice.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.TextIndexed;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Document(collection = "stories")
public class StoryIndex {

    @Id
    private String id;

    private Long authorId;

    @TextIndexed
    private String authorUsername;

    @TextIndexed
    private String title;

    @TextIndexed
    private String description;

    private List<String> genres;
    private List<String> tags;
    private String status;
    private String language;
    private int views;
    private int likes;
    private boolean published;
    private LocalDateTime createdAt;
}