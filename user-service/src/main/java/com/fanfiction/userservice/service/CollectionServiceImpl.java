package com.fanfiction.userservice.service;

import com.fanfiction.userservice.dto.*;
import com.fanfiction.userservice.entity.Collection;
import com.fanfiction.userservice.repository.CollectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CollectionServiceImpl implements CollectionService {

    private final CollectionRepository collectionRepository;

    @Override
    public List<CollectionDTO> getByUser(Long userId) {
        return collectionRepository.findByUserId(userId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<CollectionDTO> getPublicByUser(Long userId) {
        return collectionRepository.findByUserIdAndIsPublicTrue(userId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public CollectionDTO create(CollectionRequestDTO dto) {
        Collection col = new Collection();
        col.setUserId(dto.getUserId());
        col.setName(dto.getName());
        col.setDescription(dto.getDescription());
        col.setPublic(dto.isPublic());
        col.setCreatedAt(LocalDateTime.now());
        return mapToDTO(collectionRepository.save(col));
    }

    @Override
    public void toggleStory(Long collectionId, String storyId, Long userId) {
        Collection col = collectionRepository.findById(collectionId)
                .orElseThrow(() -> new RuntimeException("Colección no encontrada"));

        // Verificar que sea del usuario
        if (!col.getUserId().equals(userId)) {
            throw new RuntimeException("No tienes permiso para modificar esta colección");
        }

        if (col.getStoryIds().contains(storyId)) {
            col.getStoryIds().remove(storyId);
        } else {
            col.getStoryIds().add(storyId);
        }
        collectionRepository.save(col);
    }

    @Override
    public void delete(Long id, Long userId) {
        Collection col = collectionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Colección no encontrada"));
        if (!col.getUserId().equals(userId)) {
            throw new RuntimeException("No tienes permiso para eliminar esta colección");
        }
        collectionRepository.deleteById(id);
    }

    private CollectionDTO mapToDTO(Collection col) {
        CollectionDTO dto = new CollectionDTO();
        dto.setId(col.getId());
        dto.setUserId(col.getUserId());
        dto.setName(col.getName());
        dto.setDescription(col.getDescription());
        dto.setPublic(col.isPublic());
        dto.setCreatedAt(col.getCreatedAt());
        dto.setStoryIds(col.getStoryIds());
        return dto;
    }
}