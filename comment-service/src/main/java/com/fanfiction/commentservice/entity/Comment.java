package com.fanfiction.commentservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String storyId;

    private String chapterId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String username;

    @NotBlank
    @Column(nullable = false, length = 1000)
    private String content;

    private int likes = 0;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}