package com.fanfiction.userservice.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class CollectionDTO {
    private Long id;
    private Long userId;
    private String name;
    private String description;
    private boolean isPublic;
    private LocalDateTime createdAt;
    private List<String> storyIds;
}