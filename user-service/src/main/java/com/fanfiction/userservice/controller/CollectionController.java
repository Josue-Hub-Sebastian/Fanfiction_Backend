package com.fanfiction.userservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fanfiction.userservice.dto.CollectionDTO;
import com.fanfiction.userservice.dto.CollectionRequestDTO;
import com.fanfiction.userservice.security.JwtUtil;
import com.fanfiction.userservice.service.CollectionService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/collections")
@RequiredArgsConstructor
public class CollectionController {

 private final CollectionService collectionService;
 private final JwtUtil jwtUtil;

 //Mis colecciones
 @GetMapping("/my")
 public ResponseEntity<List<CollectionDTO>> myCollections(
         @RequestHeader("Authorization") String auth) {
     Long userId = extractUserId(auth);
     return ResponseEntity.ok(collectionService.getByUser(userId));
 }

 //Colecciones públicas de un usuario (para su perfil)
 @GetMapping("/user/{userId}/public")
 public ResponseEntity<List<CollectionDTO>> publicCollections(
         @PathVariable Long userId) {
     return ResponseEntity.ok(collectionService.getPublicByUser(userId));
 }

 //Crear colección
 @PostMapping
 public ResponseEntity<CollectionDTO> create(
         @RequestBody CollectionRequestDTO dto,
         @RequestHeader("Authorization") String auth) {
     dto.setUserId(extractUserId(auth));
     return ResponseEntity.ok(collectionService.create(dto));
 }

 //Agregar/quitar historia de colección
 @PostMapping("/{collectionId}/stories/{storyId}")
 public ResponseEntity<Void> toggleStory(
         @PathVariable Long collectionId,
         @PathVariable String storyId,
         @RequestHeader("Authorization") String auth) {
     Long userId = extractUserId(auth);
     collectionService.toggleStory(collectionId, storyId, userId);
     return ResponseEntity.ok().build();
 }

 //Eliminar colección
 @DeleteMapping("/{id}")
 public ResponseEntity<Void> delete(
         @PathVariable Long id,
         @RequestHeader("Authorization") String auth) {
     collectionService.delete(id, extractUserId(auth));
     return ResponseEntity.noContent().build();
 }

 //Que dice p haber sabes ingles
 private Long extractUserId(String auth) {
     return jwtUtil.extractUserId(auth.substring(7));
 }
}