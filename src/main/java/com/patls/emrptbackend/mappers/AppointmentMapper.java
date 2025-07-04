package com.patls.emrptbackend.mappers;

import com.patls.emrptbackend.dto.AppointmentDto;
import com.patls.emrptbackend.entities.Appointment;
import com.patls.emrptbackend.entities.Employee;
import org.springframework.stereotype.Component;

@Component
public class AppointmentMapper {

    public AppointmentDto toDto(Appointment appt) {
        if (appt == null) return null;
        return AppointmentDto.builder()
                .id(appt.getId())
                .employeeId(appt.getEmployee().getId())
                .patientId(appt.getPatientId())
                .caseId(appt.getCaseId())
                .appointmentType(appt.getAppointmentType())
                .status(appt.getStatus())
                .startTime(appt.getStartTime())
                .endTime(appt.getEndTime())
                .notes(appt.getNotes())
                .createdAt(appt.getCreatedAt())
                .updatedAt(appt.getUpdatedAt())
                .build();
    }

    public Appointment toEntity(AppointmentDto dto) {
        if (dto == null) return null;
        return Appointment.builder()
                .id(dto.getId())
                .employee(Employee.builder().id(dto.getEmployeeId()).build())
                .patientId(dto.getPatientId())
                .caseId(dto.getCaseId())
                .appointmentType(dto.getAppointmentType())
                .status(dto.getStatus())
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .notes(dto.getNotes())
                .build();
    }
}
