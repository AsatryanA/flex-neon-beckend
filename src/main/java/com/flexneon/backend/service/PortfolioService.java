package com.flexneon.backend.service;

import com.flexneon.backend.dto.content.PortfolioItemRequest;
import com.flexneon.backend.dto.content.PortfolioItemResponse;
import com.flexneon.backend.entity.PortfolioItem;
import com.flexneon.backend.repository.PortfolioItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class PortfolioService {

    private final PortfolioItemRepository repository;

    public List<PortfolioItemResponse> getAllActive() {
        log.debug("Retrieving all active portfolio items");
        List<PortfolioItemResponse> items = repository.findByActiveTrueOrderByDisplayOrderAsc().stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
        log.info("Retrieved {} active portfolio items", items.size());
        return items;
    }

    public List<PortfolioItemResponse> getAll() {
        return repository.findAllByOrderByDisplayOrderAsc().stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public PortfolioItemResponse create(PortfolioItemRequest request) {
        log.info("Creating new portfolio item: {} (Category: {})", request.getTitle(), request.getCategory());
        PortfolioItem item = PortfolioItem.builder()
            .title(request.getTitle())
            .category(request.getCategory())
            .color(request.getColor())
            .imageUrl(request.getImageUrl())
            .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
            .active(request.getActive() != null ? request.getActive() : true)
            .build();

        item = repository.save(item);
        log.info("Successfully created portfolio item with ID: {}", item.getId());
        return toResponse(item);
    }

    @Transactional
    public PortfolioItemResponse update(Long id, PortfolioItemRequest request) {
        log.info("Updating portfolio item with ID: {}", id);
        PortfolioItem item = repository.findById(id)
            .orElseThrow(() -> {
                log.error("Portfolio item not found with ID: {}", id);
                return new RuntimeException("Portfolio item not found");
            });

        log.debug("Updating portfolio item {} - Old title: {}, New title: {}",
            id, item.getTitle(), request.getTitle());

        item.setTitle(request.getTitle());
        item.setCategory(request.getCategory());
        item.setColor(request.getColor());
        item.setImageUrl(request.getImageUrl());
        if (request.getDisplayOrder() != null) {
            item.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            item.setActive(request.getActive());
        }

        item = repository.save(item);
        log.info("Successfully updated portfolio item with ID: {}", id);
        return toResponse(item);
    }

    @Transactional
    public void delete(Long id) {
        log.info("Deleting portfolio item with ID: {}", id);
        repository.deleteById(id);
        log.info("Successfully deleted portfolio item with ID: {}", id);
    }

    private PortfolioItemResponse toResponse(PortfolioItem item) {
        return PortfolioItemResponse.builder()
            .id(item.getId())
            .title(item.getTitle())
            .category(item.getCategory())
            .color(item.getColor())
            .imageUrl(item.getImageUrl())
            .displayOrder(item.getDisplayOrder())
            .active(item.getActive())
            .createdAt(item.getCreatedAt())
            .updatedAt(item.getUpdatedAt())
            .build();
    }
}
