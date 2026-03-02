package com.flexneon.backend.repository;

import com.flexneon.backend.entity.ShowcaseItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowcaseItemRepository extends JpaRepository<ShowcaseItem, Long> {
    List<ShowcaseItem> findByActiveTrueOrderByDisplayOrderAsc();
    List<ShowcaseItem> findAllByOrderByDisplayOrderAsc();
}
