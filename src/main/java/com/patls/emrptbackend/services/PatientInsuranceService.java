package com.patls.emrptbackend.services;

import com.patls.emrptbackend.dto.PatientInsuranceDto;
import com.patls.emrptbackend.entities.PatientInsurance.InsuranceType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface PatientInsuranceService {
    PatientInsuranceDto create(PatientInsuranceDto dto);
    PatientInsuranceDto update(UUID id, PatientInsuranceDto dto);
    void delete(UUID id);
    PatientInsuranceDto getById(UUID id);
    Page<PatientInsuranceDto> getAll(Pageable pageable);
    Page<PatientInsuranceDto> getByPatient(UUID patientId, Pageable pageable);
    Page<PatientInsuranceDto> getByInsurance(UUID insuranceId, Pageable pageable);
    Page<PatientInsuranceDto> getByType(InsuranceType type, Pageable pageable);
    Page<PatientInsuranceDto> getActive(Pageable pageable);
}

