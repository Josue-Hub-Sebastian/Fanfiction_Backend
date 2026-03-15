package com.fanfiction.userservice.service;

import com.fanfiction.userservice.dto.*;
import java.util.List;

public interface CollectionService {
    List<CollectionDTO> getByUser(Long userId);
    List<CollectionDTO> getPublicByUser(Long userId);
    CollectionDTO create(CollectionRequestDTO dto);
    void toggleStory(Long collectionId, String storyId, Long userId);
    void delete(Long id, Long userId);
}