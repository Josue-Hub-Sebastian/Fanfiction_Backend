package com.fanfiction.userservice.repository;

import com.fanfiction.userservice.entity.Collection;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CollectionRepository extends JpaRepository<Collection, Long> {
    List<Collection> findByUserId(Long userId);
    List<Collection> findByUserIdAndIsPublicTrue(Long userId);
}