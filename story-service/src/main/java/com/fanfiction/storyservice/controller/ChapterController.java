package com.fanfiction.storyservice.controller;
import com.fanfiction.storyservice.dto.*;
import com.fanfiction.storyservice.service.ChapterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/stories/chapters")
@RequiredArgsConstructor
public class ChapterController {
    private final ChapterService chapterService;

    @PostMapping
    public ResponseEntity<ChapterResponseDTO> create(
            @Valid @RequestBody ChapterRequestDTO dto) {
        return ResponseEntity.ok(chapterService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChapterResponseDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(chapterService.getById(id));
    }

    @GetMapping("/story/{storyId}")
    public ResponseEntity<List<ChapterResponseDTO>> getByStory(
            @PathVariable String storyId) {
        return ResponseEntity.ok(chapterService.getByStory(storyId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChapterResponseDTO> update(
            @PathVariable String id,
            @Valid @RequestBody ChapterRequestDTO dto) {
        return ResponseEntity.ok(chapterService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        chapterService.delete(id);
        return ResponseEntity.noContent().build();
    }
}