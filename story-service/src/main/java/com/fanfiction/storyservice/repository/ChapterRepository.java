package com.fanfiction.storyservice.repository;

import com.fanfiction.storyservice.entity.Chapter;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ChapterRepository extends MongoRepository<Chapter, String> {
    List<Chapter> findByStoryIdOrderByChapterNumberAsc(String storyId);
}