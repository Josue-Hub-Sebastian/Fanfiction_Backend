package com.fanfiction.commentservice.entity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CommentRequestDTO {
    @NotBlank
    private String storyId;
    private String chapterId;
    @NotNull
    private Long userId;
    @NotBlank
    private String username;
    @NotBlank
    private String content;
}