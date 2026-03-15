package com.fanfiction.storyservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChapterRequestDTO {
    @NotBlank
    private String storyId;
    private int chapterNumber;
    @NotBlank
    private String title;
    @NotBlank
    private String content;
    private boolean published = false;
}