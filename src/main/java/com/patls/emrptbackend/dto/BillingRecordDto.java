package com.patls.emrptbackend.dto;

import com.patls.emrptbackend.entities.BillingRecord.Status;
import com.patls.emrptbackend.entities.CptCode.CptCodeEnum;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillingRecordDto {
    private UUID id;
    private UUID patientId;
    private UUID treatmentId;
    private UUID appointmentId;
    private UUID caseId;
    private CptCodeEnum cptCode;
    private UUID insuranceId;
    private BigDecimal amount;
    private BigDecimal paidAmount;
    private BigDecimal balance;
    private Status status;
    private LocalDateTime billingDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

