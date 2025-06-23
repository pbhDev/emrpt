package com.patls.emrpt.dto;

import com.patls.emrpt.entities.Appointment.AppointmentType;
import com.patls.emrpt.entities.Appointment.Status;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentDto {
    private UUID id;
    private UUID employeeId;
    private UUID patientId;
    private UUID caseId;
    private AppointmentType appointmentType;
    private Status status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
