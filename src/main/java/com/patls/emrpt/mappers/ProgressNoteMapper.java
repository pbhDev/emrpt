package com.patls.emrpt.mappers;

import com.patls.emrpt.dto.ProgressNoteDto;
import com.patls.emrpt.entities.ProgressNote;
import com.patls.emrpt.entities.Employee;
import org.springframework.stereotype.Component;

@Component
public class ProgressNoteMapper {

    public ProgressNoteDto toDto(ProgressNote pn) {
        if (pn == null) return null;
        return ProgressNoteDto.builder()
                .id(pn.getId())
                .patientId(pn.getPatientId())
                .employeeId(pn.getEmployee().getId())
                .appointmentId(pn.getAppointmentId())
                .caseId(pn.getCaseId())
                .noteContent(pn.getNoteContent())
                .noteDate(pn.getNoteDate())
                .createdAt(pn.getCreatedAt())
                .updatedAt(pn.getUpdatedAt())
                .build();
    }

    public ProgressNote toEntity(ProgressNoteDto dto) {
        if (dto == null) return null;
        return ProgressNote.builder()
                .id(dto.getId())
                .patientId(dto.getPatientId())
                .employee(Employee.builder().id(dto.getEmployeeId()).build())
                .appointmentId(dto.getAppointmentId())
                .caseId(dto.getCaseId())
                .noteContent(dto.getNoteContent())
                .noteDate(dto.getNoteDate())
                .build();
    }
}
