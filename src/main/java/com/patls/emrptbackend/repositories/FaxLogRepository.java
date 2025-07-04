package com.patls.emrptbackend.repositories;


import com.patls.emrptbackend.entities.FaxLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FaxLogRepository extends JpaRepository<FaxLog, UUID> {

    Page<FaxLog> findBySentById(UUID sentById, Pageable pageable);

    Page<FaxLog> findByCaseReferenceId(UUID caseId, Pageable pageable);

    Page<FaxLog> findByFaxNumber(String faxNumber, Pageable pageable);

    Page<FaxLog> findByDirection(FaxLog.Direction direction, Pageable pageable);

    Page<FaxLog> findByStatus(FaxLog.FaxStatus status, Pageable pageable);

    Page<FaxLog> findByIsConfidentialTrue(Pageable pageable);
}