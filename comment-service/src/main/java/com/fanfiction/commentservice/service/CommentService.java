package com.fanfiction.commentservice.service;

import com.fanfiction.commentservice.entity.dto.*;
import java.util.List;

public interface CommentService {
    CommentResponseDTO create(CommentRequestDTO dto);
    List<CommentResponseDTO> getByStory(String storyId);
    List<CommentResponseDTO> getByChapter(String chapterId);
    void delete(Long id);
    long countByStory(String storyId);
}