package com.patls.emrptbackend.repositories;

import com.patls.emrptbackend.entities.Patient;
import com.patls.emrptbackend.entities.Patient.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID> {
    Page<Patient> findByStatus(Status status, Pageable pageable);
    Page<Patient> findByCity(String city, Pageable pageable);
}

