package com.fanfiction.searchservice.repository;

import com.fanfiction.searchservice.entity.StoryIndex;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import java.util.List;

public interface SearchRepository extends MongoRepository<StoryIndex, String> {

    List<StoryIndex> findByTitleContainingIgnoreCaseAndPublishedTrue(
            String title);

    List<StoryIndex> findByAuthorUsernameContainingIgnoreCaseAndPublishedTrue(
            String authorUsername);

    List<StoryIndex> findByGenresContainingAndPublishedTrue(String genre);

    List<StoryIndex> findByTagsContainingAndPublishedTrue(String tag);

    List<StoryIndex> findByStatusAndPublishedTrue(String status);

    List<StoryIndex> findByPublishedTrueOrderByViewsDesc();

    List<StoryIndex> findByPublishedTrueOrderByLikesDesc();

    List<StoryIndex> findByPublishedTrueOrderByCreatedAtDesc();

    @Query("{ 'published': true, $or: [ " +
           "{ 'title': { $regex: ?0, $options: 'i' } }, " +
           "{ 'description': { $regex: ?0, $options: 'i' } }, " +
           "{ 'tags': { $regex: ?0, $options: 'i' } }, " +
           "{ 'authorUsername': { $regex: ?0, $options: 'i' } } ] }")
    List<StoryIndex> searchAll(String keyword);
}