package com.patls.emrptbackend.mappers;

import com.patls.emrptbackend.dto.TreatmentDto;
import com.patls.emrptbackend.entities.Treatment;
import com.patls.emrptbackend.entities.Employee;
import org.springframework.stereotype.Component;

@Component
public class TreatmentMapper {

    public TreatmentDto toDto(Treatment t) {
        if (t == null) return null;
        return TreatmentDto.builder()
                .id(t.getId())
                .patientId(t.getPatientId())
                .employeeId(t.getEmployee().getId())
                .appointmentId(t.getAppointmentId())
                .caseId(t.getCaseId())
                .treatmentType(t.getTreatmentType())
                .status(t.getStatus())
                .notes(t.getNotes())
                .durationMinutes(t.getDurationMinutes())
                .effectivenessRating(t.getEffectivenessRating())
                .performedAt(t.getPerformedAt())
                .createdAt(t.getCreatedAt())
                .updatedAt(t.getUpdatedAt())
                .build();
    }

    public Treatment toEntity(TreatmentDto dto) {
        if (dto == null) return null;
        return Treatment.builder()
                .id(dto.getId())
                .patientId(dto.getPatientId())
                .employee(Employee.builder().id(dto.getEmployeeId()).build())
                .appointmentId(dto.getAppointmentId())
                .caseId(dto.getCaseId())
                .treatmentType(dto.getTreatmentType())
                .status(dto.getStatus())
                .notes(dto.getNotes())
                .durationMinutes(dto.getDurationMinutes())
                .effectivenessRating(dto.getEffectivenessRating())
                .performedAt(dto.getPerformedAt())
                .build();
    }
}
