package com.patls.emrpt.repositories;

import com.patls.emrpt.dto.PatientDto;
import com.patls.emrpt.entities.Patient;
import com.patls.emrpt.entities.Patient.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID>, JpaSpecificationExecutor<Patient> {
    Page<Patient> findByStatus(Status status, Pageable pageable);
    Page<Patient> findByCity(String city, Pageable pageable);


}

