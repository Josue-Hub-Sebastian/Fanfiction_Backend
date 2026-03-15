package com.fanfiction.storyservice.repository;

import com.fanfiction.storyservice.entity.Story;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface StoryRepository extends MongoRepository<Story, String> {
    List<Story> findByAuthorId(Long authorId);
    List<Story> findByPublishedTrue();
    List<Story> findByGenresContaining(String genre);
    List<Story> findByTitleContainingIgnoreCase(String title);
}