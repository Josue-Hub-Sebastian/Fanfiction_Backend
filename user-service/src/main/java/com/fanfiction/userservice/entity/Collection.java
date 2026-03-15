package com.fanfiction.userservice.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "collections")
@Data
public class Collection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String name;           // "Leyendo", "Por leer", "Favoritas"
    private String description;
    private boolean isPublic;    
    private LocalDateTime createdAt;

    @ElementCollection
    @CollectionTable(name = "collection_stories")
    private List<String> storyIds = new ArrayList<>(); //IDs de MongoDB
}