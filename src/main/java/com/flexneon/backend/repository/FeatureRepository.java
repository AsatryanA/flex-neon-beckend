package com.flexneon.backend.repository;

import com.flexneon.backend.entity.Feature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeatureRepository extends JpaRepository<Feature, Long> {
    List<Feature> findByActiveTrueOrderByDisplayOrderAsc();
    List<Feature> findAllByOrderByDisplayOrderAsc();
}
