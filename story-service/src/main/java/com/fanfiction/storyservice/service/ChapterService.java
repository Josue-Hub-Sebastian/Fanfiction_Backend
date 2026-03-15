package com.fanfiction.storyservice.service;
import com.fanfiction.storyservice.dto.*;
import java.util.List;
public interface ChapterService {
    ChapterResponseDTO create(ChapterRequestDTO dto);
    ChapterResponseDTO getById(String id);
    ChapterResponseDTO update(String id, ChapterRequestDTO dto);
    List<ChapterResponseDTO> getByStory(String storyId);
    void delete(String id);
}