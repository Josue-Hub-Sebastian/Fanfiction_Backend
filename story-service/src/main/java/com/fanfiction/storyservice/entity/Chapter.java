package com.fanfiction.storyservice.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection = "chapters")
public class Chapter {

    @Id
    private String id;

    private String storyId;
    private int chapterNumber;
    private String title;
    private String content;
    private boolean published = false;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}