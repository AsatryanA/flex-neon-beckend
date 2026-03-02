package com.flexneon.backend.repository;

import com.flexneon.backend.entity.CompanyValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyValueRepository extends JpaRepository<CompanyValue, Long> {
    List<CompanyValue> findByActiveTrueOrderByDisplayOrderAsc();
    List<CompanyValue> findAllByOrderByDisplayOrderAsc();
}
