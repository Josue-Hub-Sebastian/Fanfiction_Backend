package com.fanfiction.commentservice.service;

public interface LikeService {
    boolean toggleLike(String storyId, Long userId);
    long countLikes(String storyId);
    boolean hasLiked(String storyId, Long userId);	
}