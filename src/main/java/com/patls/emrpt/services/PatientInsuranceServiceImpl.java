package com.patls.emrpt.services;

import com.patls.emrpt.dto.PatientInsuranceDto;
import com.patls.emrpt.entities.PatientInsurance;
import com.patls.emrpt.entities.PatientInsurance.InsuranceType;
import com.patls.emrpt.mappers.PatientInsuranceMapper;
import com.patls.emrpt.repositories.PatientInsuranceRepository;
import com.patls.emrpt.services.PatientInsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientInsuranceServiceImpl implements PatientInsuranceService {

    private final PatientInsuranceRepository repo;
    private final PatientInsuranceMapper mapper;

    @Override
    public PatientInsuranceDto create(PatientInsuranceDto dto) {
        PatientInsurance entity = mapper.toEntity(dto);
        PatientInsurance saved = repo.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public PatientInsuranceDto update(UUID id, PatientInsuranceDto dto) {
        PatientInsurance existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("PatientInsurance not found: " + id));
        PatientInsurance toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        PatientInsurance updated = repo.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void delete(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public PatientInsuranceDto getById(UUID id) {
        PatientInsurance pi = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("PatientInsurance not found: " + id));
        return mapper.toDto(pi);
    }

    @Override
    public Page<PatientInsuranceDto> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<PatientInsuranceDto> getByPatient(UUID patientId, Pageable pageable) {
        return repo.findByPatientId(patientId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<PatientInsuranceDto> getByInsurance(UUID insuranceId, Pageable pageable) {
        return repo.findByInsuranceId(insuranceId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<PatientInsuranceDto> getByType(InsuranceType type, Pageable pageable) {
        return repo.findByInsuranceType(type, pageable).map(mapper::toDto);
    }

    @Override
    public Page<PatientInsuranceDto> getActive(Pageable pageable) {
        return repo.findByIsActiveTrue(pageable).map(mapper::toDto);
    }
}

