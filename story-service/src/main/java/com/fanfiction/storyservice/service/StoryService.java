package com.fanfiction.storyservice.service;

import com.fanfiction.storyservice.dto.*;
import java.util.List;

public interface StoryService {
    StoryResponseDTO create(StoryRequestDTO dto);
    StoryResponseDTO getById(String id);
    List<StoryResponseDTO> getAll();
    List<StoryResponseDTO> getByAuthor(Long authorId);
    List<StoryResponseDTO> getByGenre(String genre);
    StoryResponseDTO update(String id, StoryRequestDTO dto);
    void delete(String id);
}