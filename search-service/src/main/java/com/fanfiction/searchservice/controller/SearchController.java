package com.fanfiction.searchservice.controller;

import com.fanfiction.searchservice.dto.SearchResponseDTO;
import com.fanfiction.searchservice.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    //busqueda gnral
    @GetMapping
    public ResponseEntity<List<SearchResponseDTO>> search(
            @RequestParam String q) {
        return ResponseEntity.ok(searchService.searchAll(q));
    }

    //Por titulo de la historia wa
    @GetMapping("/title")
    public ResponseEntity<List<SearchResponseDTO>> byTitle(
            @RequestParam String q) {
        return ResponseEntity.ok(searchService.searchByTitle(q));
    }

    //Por el bello autor
    @GetMapping("/ ")
    public ResponseEntity<List<SearchResponseDTO>> byAuthor(
            @RequestParam String q) {
        return ResponseEntity.ok(searchService.searchByAuthor(q));
    }

    //Por genero de la historia!
    @GetMapping("/genre")
    public ResponseEntity<List<SearchResponseDTO>> byGenre(
            @RequestParam String q) {
        return ResponseEntity.ok(searchService.searchByGenre(q));
    }

    //por etiqueta 
    @GetMapping("/tag")
    public ResponseEntity<List<SearchResponseDTO>> byTag(
            @RequestParam String q) {
        return ResponseEntity.ok(searchService.searchByTag(q));
    }

    //TOPS brother
    @GetMapping("/top/views")
    public ResponseEntity<List<SearchResponseDTO>> topByViews() {
        return ResponseEntity.ok(searchService.getTopByViews());
    }

    //Top de historias del like
    @GetMapping("/top/likes")
    public ResponseEntity<List<SearchResponseDTO>> topByLikes() {
        return ResponseEntity.ok(searchService.getTopByLikes());
    }

    //Recien publicadas/leidas
    @GetMapping("/latest")
    public ResponseEntity<List<SearchResponseDTO>> latest() {
        return ResponseEntity.ok(searchService.getLatest());
    }
}