package com.patls.emrptbackend.repositories;

import com.patls.emrptbackend.entities.BillingRecord;
import com.patls.emrptbackend.entities.BillingRecord.Status;
import com.patls.emrptbackend.entities.CptCode.CptCodeEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BillingRecordRepository extends JpaRepository<BillingRecord, UUID> {
    Page<BillingRecord> findByPatientId(UUID patientId, Pageable pageable);
    Page<BillingRecord> findByTreatmentId(UUID treatmentId, Pageable pageable);
    Page<BillingRecord> findByCaseId(UUID caseId, Pageable pageable);
    Page<BillingRecord> findByAppointmentId(UUID appointmentId, Pageable pageable);
    Page<BillingRecord> findByCptCode(CptCodeEnum cptCode, Pageable pageable);
    Page<BillingRecord> findByInsuranceId(UUID insuranceId, Pageable pageable);
    Page<BillingRecord> findByStatus(Status status, Pageable pageable);
}

