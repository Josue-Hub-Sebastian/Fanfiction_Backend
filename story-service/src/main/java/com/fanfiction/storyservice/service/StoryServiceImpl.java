package com.fanfiction.storyservice.service;

import com.fanfiction.storyservice.dto.*;
import com.fanfiction.storyservice.entity.Story;
import com.fanfiction.storyservice.repository.StoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoryServiceImpl implements StoryService {

    private final StoryRepository storyRepository;

    @Override
    public StoryResponseDTO create(StoryRequestDTO dto) {
        Story story = new Story();
        story.setAuthorId(dto.getAuthorId());
        story.setAuthorUsername(dto.getAuthorUsername());
        story.setTitle(dto.getTitle());
        story.setDescription(dto.getDescription());
        story.setCoverUrl(dto.getCoverUrl());
        story.setGenres(dto.getGenres());
        story.setTags(dto.getTags());
        story.setStatus(dto.getStatus());
        story.setLanguage(dto.getLanguage());
        story.setCreatedAt(LocalDateTime.now());
        story.setUpdatedAt(LocalDateTime.now());

        return mapToDTO(storyRepository.save(story));
    }

    @Override
    public StoryResponseDTO getById(String id) {
        Story story = storyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historia no encontrada"));
        return mapToDTO(story);
    }

    @Override
    public List<StoryResponseDTO> getAll() {
        return storyRepository.findByPublishedTrue()
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<StoryResponseDTO> getByAuthor(Long authorId) {
        return storyRepository.findByAuthorId(authorId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<StoryResponseDTO> getByGenre(String genre) {
        return storyRepository.findByGenresContaining(genre)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public StoryResponseDTO update(String id, StoryRequestDTO dto) {
        Story story = storyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historia no encontrada"));

        story.setTitle(dto.getTitle());
        story.setDescription(dto.getDescription());
        story.setGenres(dto.getGenres());
        story.setTags(dto.getTags());
        story.setStatus(dto.getStatus());
        story.setUpdatedAt(LocalDateTime.now());
        story.setPublished(dto.isPublished());

        return mapToDTO(storyRepository.save(story));
    }

    @Override
    public void delete(String id) {
        storyRepository.deleteById(id);
    }

    private StoryResponseDTO mapToDTO(Story story) {
        StoryResponseDTO dto = new StoryResponseDTO();
        dto.setId(story.getId());
        dto.setAuthorId(story.getAuthorId());
        dto.setAuthorUsername(story.getAuthorUsername());
        dto.setTitle(story.getTitle());
        dto.setDescription(story.getDescription());
        dto.setCoverUrl(story.getCoverUrl());
        dto.setGenres(story.getGenres());
        dto.setTags(story.getTags());
        dto.setStatus(story.getStatus());
        dto.setViews(story.getViews());
        dto.setLikes(story.getLikes());
        dto.setPublished(story.isPublished());
        dto.setCreatedAt(story.getCreatedAt());
        return dto;
    }
}