package com.patls.emrpt.services;

import com.patls.emrpt.dto.PatientDto;
import com.patls.emrpt.entities.Patient;
import com.patls.emrpt.entities.Patient.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface PatientService {
    PatientDto createPatient(PatientDto patientDto);
    PatientDto updatePatient(UUID id, PatientDto patientDto);
    void deletePatient(UUID id);
    PatientDto getPatientById(UUID id);
    Page<PatientDto> getAllPatients(Pageable pageable);
    Page<PatientDto> getPatientsByStatus(Status status, Pageable pageable);
    Page<PatientDto> getPatientsByCity(String city, Pageable pageable);
   // List<PatientDto> searchByName(String firstName, String lastName, String dob);

    List<PatientDto> search(String firstName, String lastName, String dob);
    //List<Patient> search(String name, String dob);
}
