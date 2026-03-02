package com.flexneon.backend.repository;

import com.flexneon.backend.entity.Occasion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OccasionRepository extends JpaRepository<Occasion, Long> {
    List<Occasion> findByActiveTrueOrderByDisplayOrderAsc();
    List<Occasion> findAllByOrderByDisplayOrderAsc();
}
