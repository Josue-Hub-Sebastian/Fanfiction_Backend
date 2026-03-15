package com.fanfiction.searchservice.service;

import com.fanfiction.searchservice.dto.SearchResponseDTO;
import java.util.List;

public interface SearchService {
    List<SearchResponseDTO> searchAll(String keyword);
    List<SearchResponseDTO> searchByTitle(String title);
    List<SearchResponseDTO> searchByAuthor(String author);
    List<SearchResponseDTO> searchByGenre(String genre);
    List<SearchResponseDTO> searchByTag(String tag);
    List<SearchResponseDTO> getTopByViews();
    List<SearchResponseDTO> getTopByLikes();
    List<SearchResponseDTO> getLatest();
}