package com.patls.emrptbackend.services;

import com.patls.emrptbackend.dto.PatientDto;
import com.patls.emrptbackend.entities.Patient.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface PatientService {
    PatientDto createPatient(PatientDto patientDto);
    PatientDto updatePatient(UUID id, PatientDto patientDto);
    void deletePatient(UUID id);
    PatientDto getPatientById(UUID id);
    Page<PatientDto> getAllPatients(Pageable pageable);
    Page<PatientDto> getPatientsByStatus(Status status, Pageable pageable);
    Page<PatientDto> getPatientsByCity(String city, Pageable pageable);
}
