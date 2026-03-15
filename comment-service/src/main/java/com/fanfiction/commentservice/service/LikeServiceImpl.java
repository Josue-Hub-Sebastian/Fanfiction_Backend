package com.fanfiction.commentservice.service;

import com.fanfiction.commentservice.entity.Like;
import com.fanfiction.commentservice.repository.LikeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LikeServiceImpl implements LikeService {

    private final LikeRepository likeRepository;
    private final RestTemplate restTemplate; 

    @Override
    public boolean toggleLike(String storyId, Long userId) {
        boolean alreadyLiked = likeRepository
            .existsByStoryIdAndUserId(storyId, userId);

        if (alreadyLiked) {
            likeRepository.deleteByStoryIdAndUserId(storyId, userId);
        } else {
            Like like = new Like();
            like.setStoryId(storyId);
            like.setUserId(userId);
            like.setCreatedAt(LocalDateTime.now());
            likeRepository.save(like);
        }

        //Sincronizado de contador olvide esto
        long total = likeRepository.countByStoryId(storyId);
        syncLikesToStory(storyId, total);

        return !alreadyLiked;
    }

    
    private void syncLikesToStory(String storyId, long total) {
        try {
        	restTemplate.put(
        		    "http://story-service/api/stories/" + storyId + "/likes",
        		    Map.of("likes", total)
        		);
        } catch (Exception e) {
            System.out.println("jajaja error pendejo ven a Like serviceImpl o solo borrame");
        }
    }
    @Override
    public long countLikes(String storyId) {
        return likeRepository.countByStoryId(storyId);
    }

    @Override
    public boolean hasLiked(String storyId, Long userId) {
        return likeRepository.existsByStoryIdAndUserId(storyId, userId);
    }
}