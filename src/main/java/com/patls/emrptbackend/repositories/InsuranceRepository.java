package com.patls.emrptbackend.repositories;

import com.patls.emrptbackend.entities.Insurance;
import com.patls.emrptbackend.entities.Insurance.InsuranceType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface InsuranceRepository extends JpaRepository<Insurance, UUID> {
    Page<Insurance> findByIsActiveTrue(Pageable pageable);
    Page<Insurance> findByInsuranceType(InsuranceType type, Pageable pageable);
    Page<Insurance> findByNameContainingIgnoreCase(String name, Pageable pageable);
}

