package com.fanfiction.commentservice.entity.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentResponseDTO {
    private Long id;
    private String storyId;
    private String chapterId;
    private Long userId;
    private String username;
    private String content;
    private int likes;
    private LocalDateTime createdAt;
}