package com.fanfiction.storyservice.service;
import com.fanfiction.storyservice.dto.*;
import com.fanfiction.storyservice.entity.Chapter;
import com.fanfiction.storyservice.repository.ChapterRepository;
import com.fanfiction.storyservice.repository.StoryRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChapterServiceImpl implements ChapterService {
    private final ChapterRepository chapterRepository;
    private final StoryRepository storyRepository;

    @Override
    public ChapterResponseDTO create(ChapterRequestDTO dto) {
        Chapter chapter = new Chapter();
        chapter.setStoryId(dto.getStoryId());
        chapter.setChapterNumber(dto.getChapterNumber());
        chapter.setTitle(dto.getTitle());
        chapter.setContent(dto.getContent());
        chapter.setPublished(dto.isPublished());
        chapter.setCreatedAt(LocalDateTime.now());
        chapter.setUpdatedAt(LocalDateTime.now());
        ChapterResponseDTO result = mapToDTO(chapterRepository.save(chapter));

        //Si el capítulo se publica, publicar la obra también
        if (dto.isPublished()) {
            publishParentStory(dto.getStoryId());
        }

        return result;
    }

    @Override
    public ChapterResponseDTO getById(String id) {
        Chapter chapter = chapterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Capítulo no encontrado"));
        return mapToDTO(chapter);
    }

    @Override
    public ChapterResponseDTO update(String id, ChapterRequestDTO dto) {
        Chapter chapter = chapterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Capítulo no encontrado"));
        chapter.setTitle(dto.getTitle());
        chapter.setContent(dto.getContent());
        chapter.setPublished(dto.isPublished());
        chapter.setChapterNumber(dto.getChapterNumber());
        chapter.setUpdatedAt(LocalDateTime.now());
        ChapterResponseDTO result = mapToDTO(chapterRepository.save(chapter));

        //Si el capítulo se publica, publicar la obra también
        if (dto.isPublished()) {
            publishParentStory(dto.getStoryId());
        }

        return result;
    }

    @Override
    public List<ChapterResponseDTO> getByStory(String storyId) {
        return chapterRepository
                .findByStoryIdOrderByChapterNumberAsc(storyId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public void delete(String id) {
        chapterRepository.deleteById(id);
    }

    private ChapterResponseDTO mapToDTO(Chapter chapter) {
        ChapterResponseDTO dto = new ChapterResponseDTO();
        dto.setId(chapter.getId());
        dto.setStoryId(chapter.getStoryId());
        dto.setChapterNumber(chapter.getChapterNumber());
        dto.setTitle(chapter.getTitle());
        dto.setContent(chapter.getContent());
        dto.setPublished(chapter.isPublished());
        dto.setCreatedAt(chapter.getCreatedAt());
        return dto;
    }
    
    
    private void publishParentStory(String storyId) {
        storyRepository.findById(storyId).ifPresent(story -> {
            if (!story.isPublished()) {
                story.setPublished(true);
                story.setUpdatedAt(LocalDateTime.now());
                storyRepository.save(story);
            }
        });
    }
}