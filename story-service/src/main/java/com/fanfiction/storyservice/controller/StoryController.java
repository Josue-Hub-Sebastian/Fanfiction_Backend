package com.fanfiction.storyservice.controller;

import com.fanfiction.storyservice.dto.*;
import com.fanfiction.storyservice.service.StoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestHeader;
import com.fanfiction.storyservice.security.JwtUtil;
import java.util.List;

@RestController
@RequestMapping("/api/stories")
@RequiredArgsConstructor
public class StoryController {

    private final StoryService storyService;
    private final JwtUtil jwtUtil;

    
    
    private Long getUserIdFromHeader(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return jwtUtil.extractUserId(authHeader.substring(7));
        }
        throw new RuntimeException("Token inválido");
    }

    private String getUsernameFromHeader(String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return jwtUtil.extractUsername(authHeader.substring(7));
        }
        throw new RuntimeException("Token inválido");
    }
    
    
    
    @PostMapping
    public ResponseEntity<StoryResponseDTO> create(
            @Valid @RequestBody StoryRequestDTO dto,
            @RequestHeader("Authorization") String authHeader) { 
        dto.setAuthorId(getUserIdFromHeader(authHeader));
        dto.setAuthorUsername(getUsernameFromHeader(authHeader));
        
        return ResponseEntity.ok(storyService.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<StoryResponseDTO>> getAll() {
        return ResponseEntity.ok(storyService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StoryResponseDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(storyService.getById(id));
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<StoryResponseDTO>> getByAuthor(
            @PathVariable Long authorId) {
        return ResponseEntity.ok(storyService.getByAuthor(authorId));
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<StoryResponseDTO>> getByGenre(
            @PathVariable String genre) {
        return ResponseEntity.ok(storyService.getByGenre(genre));
    }

    
 // StoryController.java — no modificaste el PUT y DELETE wbn
    @PutMapping("/{id}")
    public ResponseEntity<StoryResponseDTO> update(
            @PathVariable String id,
            @Valid @RequestBody StoryRequestDTO dto,
            @RequestHeader("Authorization") String authHeader) {
        
        Long requestingUserId = getUserIdFromHeader(authHeader);
        StoryResponseDTO existing = storyService.getById(id);
        
        //Verificar propiedad
        if (!existing.getAuthorId().equals(requestingUserId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .build();
        }
        
        return ResponseEntity.ok(storyService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String id,
            @RequestHeader("Authorization") String authHeader) {
        
        Long requestingUserId = getUserIdFromHeader(authHeader);
        StoryResponseDTO existing = storyService.getById(id);
        
        //Verificar propiedad
        if (!existing.getAuthorId().equals(requestingUserId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .build();
        }
        
        storyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}