package com.patls.emrptbackend.repositories;

import com.patls.emrptbackend.entities.ProgressNote;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProgressNoteRepository extends JpaRepository<ProgressNote, UUID> {
    Page<ProgressNote> findByPatientId(UUID patientId, Pageable pageable);
    Page<ProgressNote> findByEmployee_Id(UUID employeeId, Pageable pageable);
    Page<ProgressNote> findByCaseId(UUID caseId, Pageable pageable);
    Page<ProgressNote> findByAppointmentId(UUID appointmentId, Pageable pageable);
}
