package com.patls.emrpt.repositories;

import com.patls.emrpt.entities.Insurance;
import com.patls.emrpt.entities.Insurance.InsuranceType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InsuranceRepository extends JpaRepository<Insurance, UUID> {
    Page<Insurance> findByIsActiveTrue(Pageable pageable);
    Page<Insurance> findByInsuranceType(InsuranceType type, Pageable pageable);
    List<Insurance> findByNameContainingIgnoreCase(String name);
}

