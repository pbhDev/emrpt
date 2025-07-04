package com.patls.emrptbackend.services;

import com.patls.emrptbackend.dto.BillingRecordDto;
import com.patls.emrptbackend.entities.BillingRecord.Status;
import com.patls.emrptbackend.entities.CptCode.CptCodeEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface BillingRecordService {
    BillingRecordDto createBillingRecord(BillingRecordDto dto);
    BillingRecordDto updateBillingRecord(UUID id, BillingRecordDto dto);
    void deleteBillingRecord(UUID id);
    BillingRecordDto getBillingRecordById(UUID id);
    Page<BillingRecordDto> getAllBillingRecords(Pageable pageable);
    Page<BillingRecordDto> getByPatient(UUID patientId, Pageable pageable);
    Page<BillingRecordDto> getByTreatment(UUID treatmentId, Pageable pageable);
    Page<BillingRecordDto> getByCase(UUID caseId, Pageable pageable);
    Page<BillingRecordDto> getByAppointment(UUID appointmentId, Pageable pageable);
    Page<BillingRecordDto> getByCptCode(CptCodeEnum cptCode, Pageable pageable);
    Page<BillingRecordDto> getByInsurance(UUID insuranceId, Pageable pageable);
    Page<BillingRecordDto> getByStatus(Status status, Pageable pageable);
}

