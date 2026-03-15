package com.fanfiction.commentservice.repository;

import com.fanfiction.commentservice.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByStoryIdOrderByCreatedAtDesc(String storyId);
    List<Comment> findByChapterId(String chapterId);
    List<Comment> findByUserId(Long userId);
    long countByStoryId(String storyId);
}