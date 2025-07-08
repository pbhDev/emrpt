package com.patls.emrpt.services;

import com.patls.emrpt.dto.CaseDto;
import com.patls.emrpt.entities.Case.CaseType;
import com.patls.emrpt.entities.Case.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CaseService {
    CaseDto createCase(CaseDto caseDto);
    CaseDto updateCase(UUID id, CaseDto caseDto);
    void deleteCase(UUID id);
    CaseDto getCaseById(UUID id);
    Page<CaseDto> getAllCases(Pageable pageable);
    Page<CaseDto> getByPatient(UUID patientId, Pageable pageable);
    Page<CaseDto> getByStatus(Status status, Pageable pageable);
    Page<CaseDto> getByType(CaseType caseType, Pageable pageable);
    Page<CaseDto> getByDiagnosisCode(String diagnosisCode, Pageable pageable);
}

