package com.patls.emrptbackend.repositories;

import com.patls.emrptbackend.entities.Treatment;
import com.patls.emrptbackend.entities.Treatment.Status;
import com.patls.emrptbackend.entities.Treatment.TreatmentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TreatmentRepository extends JpaRepository<Treatment, UUID> {
    Page<Treatment> findByPatientId(UUID patientId, Pageable pageable);
    Page<Treatment> findByEmployee_Id(UUID employeeId, Pageable pageable);
    Page<Treatment> findByCaseId(UUID caseId, Pageable pageable);
    Page<Treatment> findByAppointmentId(UUID appointmentId, Pageable pageable);
    Page<Treatment> findByStatus(Status status, Pageable pageable);
    Page<Treatment> findByTreatmentType(TreatmentType type, Pageable pageable);
}

