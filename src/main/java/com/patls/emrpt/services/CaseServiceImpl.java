package com.patls.emrpt.services;

import com.patls.emrpt.dto.CaseDto;
import com.patls.emrpt.entities.Case;
import com.patls.emrpt.entities.Case.CaseType;
import com.patls.emrpt.entities.Case.Status;
import com.patls.emrpt.mappers.CaseMapper;
import com.patls.emrpt.repositories.CaseRepository;
import com.patls.emrpt.services.CaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CaseServiceImpl implements CaseService {

    private final CaseRepository repo;
    private final CaseMapper mapper;

    @Override
    public CaseDto createCase(CaseDto dto) {
        Case c = mapper.toEntity(dto);
        Case saved = repo.save(c);
        return mapper.toDto(saved);
    }

    @Override
    public CaseDto updateCase(UUID id, CaseDto dto) {
        Case existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Case not found: " + id));
        Case toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        Case updated = repo.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteCase(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public CaseDto getCaseById(UUID id) {
        Case c = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Case not found: " + id));
        return mapper.toDto(c);
    }

    @Override
    public Page<CaseDto> getAllCases(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<CaseDto> getByPatient(UUID patientId, Pageable pageable) {
        return repo.findByPatientId(patientId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<CaseDto> getByStatus(Status status, Pageable pageable) {
        return repo.findByStatus(status, pageable).map(mapper::toDto);
    }

    @Override
    public Page<CaseDto> getByType(CaseType caseType, Pageable pageable) {
        return repo.findByCaseType(caseType, pageable).map(mapper::toDto);
    }

    @Override
    public Page<CaseDto> getByDiagnosisCode(String diagnosisCode, Pageable pageable) {
        return repo.findByDiagnosisCode(diagnosisCode, pageable).map(mapper::toDto);
    }
}
