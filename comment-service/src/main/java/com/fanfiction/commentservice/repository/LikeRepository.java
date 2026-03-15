package com.fanfiction.commentservice.repository;

import com.fanfiction.commentservice.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long> {
    Optional<Like> findByStoryIdAndUserId(String storyId, Long userId);
    long countByStoryId(String storyId);
    boolean existsByStoryIdAndUserId(String storyId, Long userId);
    void deleteByStoryIdAndUserId(String storyId, Long userId);
}