package com.patls.emrptbackend.dto;


import com.patls.emrptbackend.entities.PatientInsurance.InsuranceType;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientInsuranceDto {
    private UUID id;
    private UUID patientId;
    private UUID insuranceId;
    private InsuranceType insuranceType;
    private String policyNumber;
    private String groupNumber;
    private boolean isActive;
    private LocalDate effectiveDate;
    private LocalDate expirationDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

