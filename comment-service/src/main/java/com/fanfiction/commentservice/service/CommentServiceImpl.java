package com.fanfiction.commentservice.service;

import com.fanfiction.commentservice.entity.dto.*;
import com.fanfiction.commentservice.entity.Comment;
import com.fanfiction.commentservice.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;

    @Override
    public CommentResponseDTO create(CommentRequestDTO dto) {
        Comment comment = new Comment();
        comment.setStoryId(dto.getStoryId());
        comment.setChapterId(dto.getChapterId());
        comment.setUserId(dto.getUserId());
        comment.setUsername(dto.getUsername());
        comment.setContent(dto.getContent());
        return mapToDTO(commentRepository.save(comment));
    }

    @Override
    public List<CommentResponseDTO> getByStory(String storyId) {
        return commentRepository.findByStoryIdOrderByCreatedAtDesc(storyId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<CommentResponseDTO> getByChapter(String chapterId) {
        return commentRepository.findByChapterId(chapterId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        commentRepository.deleteById(id);
    }

    @Override
    public long countByStory(String storyId) {
        return commentRepository.countByStoryId(storyId);
    }

    private CommentResponseDTO mapToDTO(Comment comment) {
        CommentResponseDTO dto = new CommentResponseDTO();
        dto.setId(comment.getId());
        dto.setStoryId(comment.getStoryId());
        dto.setChapterId(comment.getChapterId());
        dto.setUserId(comment.getUserId());
        dto.setUsername(comment.getUsername());
        dto.setContent(comment.getContent());
        dto.setLikes(comment.getLikes());
        dto.setCreatedAt(comment.getCreatedAt());
        return dto;
    }
}