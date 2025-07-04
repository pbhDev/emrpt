package com.patls.emrptbackend.mappers;


import com.patls.emrptbackend.dto.BillingRecordDto;
import com.patls.emrptbackend.entities.BillingRecord;
import org.springframework.stereotype.Component;

@Component
public class BillingRecordMapper {

    public BillingRecordDto toDto(BillingRecord br) {
        if (br == null) return null;
        return BillingRecordDto.builder()
                .id(br.getId())
                .patientId(br.getPatientId())
                .treatmentId(br.getTreatmentId())
                .appointmentId(br.getAppointmentId())
                .caseId(br.getCaseId())
                .cptCode(br.getCptCode())
                .insuranceId(br.getInsuranceId())
                .amount(br.getAmount())
                .paidAmount(br.getPaidAmount())
                .balance(br.getBalance())
                .status(br.getStatus())
                .billingDate(br.getBillingDate())
                .createdAt(br.getCreatedAt())
                .updatedAt(br.getUpdatedAt())
                .build();
    }

    public BillingRecord toEntity(BillingRecordDto dto) {
        if (dto == null) return null;
        return BillingRecord.builder()
                .id(dto.getId())
                .patientId(dto.getPatientId())
                .treatmentId(dto.getTreatmentId())
                .appointmentId(dto.getAppointmentId())
                .caseId(dto.getCaseId())
                .cptCode(dto.getCptCode())
                .insuranceId(dto.getInsuranceId())
                .amount(dto.getAmount())
                .paidAmount(dto.getPaidAmount())
                .balance(dto.getBalance())
                .status(dto.getStatus())
                .billingDate(dto.getBillingDate())
                .build();
    }
}

