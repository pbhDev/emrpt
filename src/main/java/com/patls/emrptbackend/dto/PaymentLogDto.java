package com.patls.emrptbackend.dto;

import com.patls.emrptbackend.entities.PaymentLog.PayerType;
import com.patls.emrptbackend.entities.PaymentLog.PaymentMethod;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentLogDto {
    private UUID id;
    private PayerType payerType;
    private UUID payerId;
    private UUID billingRecordId;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
    private LocalDate transactionDate;
    private UUID receivedById;
    private String referenceNumber;
    private String notes;
    private UUID caseId;
    private UUID appointmentId;
    private boolean isRefund;
    private String currency;
    private UUID createdById;
    private UUID updatedById;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

