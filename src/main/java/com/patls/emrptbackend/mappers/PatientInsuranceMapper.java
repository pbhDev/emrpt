package com.patls.emrptbackend.mappers;

import com.patls.emrptbackend.dto.PatientInsuranceDto;
import com.patls.emrptbackend.entities.PatientInsurance;
import org.springframework.stereotype.Component;

@Component
public class PatientInsuranceMapper {

    public PatientInsuranceDto toDto(PatientInsurance pi) {
        if (pi == null) return null;
        return PatientInsuranceDto.builder()
                .id(pi.getId())
                .patientId(pi.getPatientId())
                .insuranceId(pi.getInsuranceId())
                .insuranceType(pi.getInsuranceType())
                .policyNumber(pi.getPolicyNumber())
                .groupNumber(pi.getGroupNumber())
                .isActive(pi.isActive())
                .effectiveDate(pi.getEffectiveDate())
                .expirationDate(pi.getExpirationDate())
                .createdAt(pi.getCreatedAt())
                .updatedAt(pi.getUpdatedAt())
                .build();
    }

    public PatientInsurance toEntity(PatientInsuranceDto dto) {
        if (dto == null) return null;
        return PatientInsurance.builder()
                .id(dto.getId())
                .patientId(dto.getPatientId())
                .insuranceId(dto.getInsuranceId())
                .insuranceType(dto.getInsuranceType())
                .policyNumber(dto.getPolicyNumber())
                .groupNumber(dto.getGroupNumber())
                .isActive(dto.isActive())
                .effectiveDate(dto.getEffectiveDate())
                .expirationDate(dto.getExpirationDate())
                .build();
    }
}

