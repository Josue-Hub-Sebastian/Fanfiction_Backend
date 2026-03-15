package com.fanfiction.commentservice.controller;

import com.fanfiction.commentservice.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/comments/likes")
@RequiredArgsConstructor
public class LikeController {

    private final LikeService likeService;

    @PostMapping("/{storyId}/user/{userId}")
    public ResponseEntity<Map<String, Object>> toggleLike(
            @PathVariable String storyId,
            @PathVariable Long userId) {
        boolean liked = likeService.toggleLike(storyId, userId);
        long total = likeService.countLikes(storyId);
        return ResponseEntity.ok(Map.of(
            "liked", liked,
            "totalLikes", total
        ));
    }

    @GetMapping("/{storyId}/count")
    public ResponseEntity<Map<String, Long>> countLikes(
            @PathVariable String storyId) {
        return ResponseEntity.ok(
            Map.of("totalLikes", likeService.countLikes(storyId)));
    }

    @GetMapping("/{storyId}/user/{userId}")
    public ResponseEntity<Map<String, Boolean>> hasLiked(
            @PathVariable String storyId,
            @PathVariable Long userId) {
        return ResponseEntity.ok(
            Map.of("hasLiked", likeService.hasLiked(storyId, userId)));
    }
}