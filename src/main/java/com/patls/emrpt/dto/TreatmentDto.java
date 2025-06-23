package com.patls.emrpt.dto;

import com.patls.emrpt.entities.Treatment.Status;
import com.patls.emrpt.entities.Treatment.TreatmentType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TreatmentDto {
    private UUID id;
    private UUID patientId;
    private UUID employeeId;
    private UUID appointmentId;
    private UUID caseId;
    private TreatmentType treatmentType;
    private Status status;
    private String notes;
    private Integer durationMinutes;
    private Integer effectivenessRating;
    private LocalDateTime performedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

