package com.flexneon.backend.repository;

import com.flexneon.backend.entity.RentalPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RentalPackageRepository extends JpaRepository<RentalPackage, Long> {
    List<RentalPackage> findByActiveTrueOrderByDisplayOrderAsc();
    List<RentalPackage> findAllByOrderByDisplayOrderAsc();
}
