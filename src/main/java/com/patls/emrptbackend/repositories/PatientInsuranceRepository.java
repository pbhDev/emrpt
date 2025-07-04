package com.patls.emrptbackend.repositories;


import com.patls.emrptbackend.entities.PatientInsurance;
import com.patls.emrptbackend.entities.PatientInsurance.InsuranceType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PatientInsuranceRepository extends JpaRepository<PatientInsurance, UUID> {
    Page<PatientInsurance> findByPatientId(UUID patientId, Pageable pageable);
    Page<PatientInsurance> findByInsuranceId(UUID insuranceId, Pageable pageable);
    Page<PatientInsurance> findByInsuranceType(InsuranceType insuranceType, Pageable pageable);
    Page<PatientInsurance> findByIsActiveTrue(Pageable pageable);
}
