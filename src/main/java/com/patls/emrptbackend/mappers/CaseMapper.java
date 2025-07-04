package com.patls.emrptbackend.mappers;

import com.patls.emrptbackend.dto.CaseDto;
import com.patls.emrptbackend.entities.Case;
import org.springframework.stereotype.Component;

@Component
public class CaseMapper {

    public CaseDto toDto(Case c) {
        if (c == null) return null;
        return CaseDto.builder()
                .id(c.getId())
                .patientId(c.getPatientId())
                .primaryPractitionerId(c.getPrimaryPractitionerId())
                .supervisingPractitionerId(c.getSupervisingPractitionerId())
                .clinicId(c.getClinicId())
                .title(c.getTitle())
                .description(c.getDescription())
                .diagnosisCode(c.getDiagnosisCode())
                .caseType(c.getCaseType())
                .priority(c.getPriority())
                .status(c.getStatus())
                .startDate(c.getStartDate())
                .endDate(c.getEndDate())
                .referringProvider(c.getReferringProvider())
                .goals(c.getGoals())
                .treatmentPlan(c.getTreatmentPlan())
                .outcomeSummary(c.getOutcomeSummary())
                .notes(c.getNotes())
                .createdAt(c.getCreatedAt())
                .updatedAt(c.getUpdatedAt())
                .build();
    }

    public Case toEntity(CaseDto dto) {
        if (dto == null) return null;
        return Case.builder()
                .id(dto.getId())
                .patientId(dto.getPatientId())
                .primaryPractitionerId(dto.getPrimaryPractitionerId())
                .supervisingPractitionerId(dto.getSupervisingPractitionerId())
                .clinicId(dto.getClinicId())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .diagnosisCode(dto.getDiagnosisCode())
                .caseType(dto.getCaseType())
                .priority(dto.getPriority())
                .status(dto.getStatus())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .referringProvider(dto.getReferringProvider())
                .goals(dto.getGoals())
                .treatmentPlan(dto.getTreatmentPlan())
                .outcomeSummary(dto.getOutcomeSummary())
                .notes(dto.getNotes())
                .build();
    }
}

