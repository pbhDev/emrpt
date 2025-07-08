package com.patls.emrpt.services;


import com.patls.emrpt.dto.TreatmentDto;
import com.patls.emrpt.entities.Treatment.Status;
import com.patls.emrpt.entities.Treatment.TreatmentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface TreatmentService {
    TreatmentDto createTreatment(TreatmentDto dto);
    TreatmentDto updateTreatment(UUID id, TreatmentDto dto);
    void deleteTreatment(UUID id);
    TreatmentDto getTreatmentById(UUID id);
    Page<TreatmentDto> getAllTreatments(Pageable pageable);
    Page<TreatmentDto> getByPatient(UUID patientId, Pageable pageable);
    Page<TreatmentDto> getByEmployee(UUID employeeId, Pageable pageable);
    Page<TreatmentDto> getByCase(UUID caseId, Pageable pageable);
    Page<TreatmentDto> getByAppointment(UUID appointmentId, Pageable pageable);
    Page<TreatmentDto> getByStatus(Status status, Pageable pageable);
    Page<TreatmentDto> getByType(TreatmentType type, Pageable pageable);
}
