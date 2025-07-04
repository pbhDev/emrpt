package com.patls.emrptbackend.repositories;

import com.patls.emrptbackend.entities.Case;
import com.patls.emrptbackend.entities.Case.CaseType;
import com.patls.emrptbackend.entities.Case.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CaseRepository extends JpaRepository<Case, UUID> {
    Page<Case> findByPatientId(UUID patientId, Pageable pageable);
    Page<Case> findByStatus(Status status, Pageable pageable);
    Page<Case> findByCaseType(CaseType caseType, Pageable pageable);
    Page<Case> findByDiagnosisCode(String diagnosisCode, Pageable pageable);
}

