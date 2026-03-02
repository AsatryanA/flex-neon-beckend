package com.flexneon.backend.repository;

import com.flexneon.backend.entity.StorySection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StorySectionRepository extends JpaRepository<StorySection, Long> {
    List<StorySection> findByActiveTrueOrderByDisplayOrderAsc();
    List<StorySection> findAllByOrderByDisplayOrderAsc();
}
