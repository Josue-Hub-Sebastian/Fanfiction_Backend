package com.fanfiction.storyservice.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ChapterResponseDTO {
    private String id;
    private String storyId;
    private int chapterNumber;
    private String title;
    private String content;
    private boolean published;
    private LocalDateTime createdAt;
}