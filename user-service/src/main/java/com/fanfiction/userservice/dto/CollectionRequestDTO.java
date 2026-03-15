package com.fanfiction.userservice.dto;

import lombok.Data;

@Data
public class CollectionRequestDTO {
    private Long userId; // se setea desde el JWT, no del body
    private String name;
    private String description;
    private boolean isPublic;
}