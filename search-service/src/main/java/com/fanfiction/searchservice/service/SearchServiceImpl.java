package com.fanfiction.searchservice.service;

import com.fanfiction.searchservice.dto.SearchResponseDTO;
import com.fanfiction.searchservice.entity.StoryIndex;
import com.fanfiction.searchservice.repository.SearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {

    private final SearchRepository searchRepository;

    @Override
    public List<SearchResponseDTO> searchAll(String keyword) {
        return searchRepository.searchAll(keyword)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SearchResponseDTO> searchByTitle(String title) {
        return searchRepository
                .findByTitleContainingIgnoreCaseAndPublishedTrue(title)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SearchResponseDTO> searchByAuthor(String author) {
        return searchRepository
                .findByAuthorUsernameContainingIgnoreCaseAndPublishedTrue(author)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SearchResponseDTO> searchByGenre(String genre) {
        return searchRepository
                .findByGenresContainingAndPublishedTrue(genre)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SearchResponseDTO> searchByTag(String tag) {
        return searchRepository
                .findByTagsContainingAndPublishedTrue(tag)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SearchResponseDTO> getTopByViews() {
        return searchRepository.findByPublishedTrueOrderByViewsDesc()
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SearchResponseDTO> getTopByLikes() {
        return searchRepository.findByPublishedTrueOrderByLikesDesc()
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<SearchResponseDTO> getLatest() {
        return searchRepository.findByPublishedTrueOrderByCreatedAtDesc()
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private SearchResponseDTO mapToDTO(StoryIndex story) {
        SearchResponseDTO dto = new SearchResponseDTO();
        dto.setId(story.getId());
        dto.setTitle(story.getTitle());
        dto.setDescription(story.getDescription());
        dto.setAuthorUsername(story.getAuthorUsername());
        dto.setGenres(story.getGenres());
        dto.setTags(story.getTags());
        dto.setStatus(story.getStatus());
        dto.setViews(story.getViews());
        dto.setLikes(story.getLikes());
        dto.setCreatedAt(story.getCreatedAt());
        return dto;
    }
}