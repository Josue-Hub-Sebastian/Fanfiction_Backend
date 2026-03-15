package com.fanfiction.commentservice.controller;

import com.fanfiction.commentservice.entity.dto.*;
import com.fanfiction.commentservice.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<CommentResponseDTO> create(
            @Valid @RequestBody CommentRequestDTO dto) {
        return ResponseEntity.ok(commentService.create(dto));
    }

    @GetMapping("/story/{storyId}")
    public ResponseEntity<List<CommentResponseDTO>> getByStory(
            @PathVariable String storyId) {
        return ResponseEntity.ok(commentService.getByStory(storyId));
    }

    @GetMapping("/chapter/{chapterId}")
    public ResponseEntity<List<CommentResponseDTO>> getByChapter(
            @PathVariable String chapterId) {
        return ResponseEntity.ok(commentService.getByChapter(chapterId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        commentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/story/{storyId}/count")
    public ResponseEntity<Map<String, Long>> count(
            @PathVariable String storyId) {
        return ResponseEntity.ok(
            Map.of("total", commentService.countByStory(storyId)));
    }
}