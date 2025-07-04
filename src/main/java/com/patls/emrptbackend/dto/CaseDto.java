package com.patls.emrptbackend.dto;

import com.patls.emrptbackend.entities.Case.CaseType;
import com.patls.emrptbackend.entities.Case.Priority;
import com.patls.emrptbackend.entities.Case.Status;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CaseDto {
    private UUID id;
    private UUID patientId;
    private UUID primaryPractitionerId;
    private UUID supervisingPractitionerId;
    private UUID clinicId;
    private String title;
    private String description;
    private String diagnosisCode;
    private CaseType caseType;
    private Priority priority;
    private Status status;
    private LocalDate startDate;
    private LocalDate endDate;
    private String referringProvider;
    private String goals;
    private String treatmentPlan;
    private String outcomeSummary;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
