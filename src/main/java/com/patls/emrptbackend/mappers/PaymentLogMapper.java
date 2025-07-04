package com.patls.emrptbackend.mappers;

import com.patls.emrptbackend.dto.PaymentLogDto;
import com.patls.emrptbackend.entities.PaymentLog;
import org.springframework.stereotype.Component;

@Component
public class PaymentLogMapper {

    public PaymentLogDto toDto(PaymentLog p) {
        if (p == null) return null;
        return PaymentLogDto.builder()
                .id(p.getId())
                .payerType(p.getPayerType())
                .payerId(p.getPayerId())
                .billingRecordId(p.getBillingRecord() != null ? p.getBillingRecord().getId() : null)
                .amount(p.getAmount())
                .paymentMethod(p.getPaymentMethod())
                .transactionDate(p.getTransactionDate())
                .receivedById(p.getReceivedBy() != null ? p.getReceivedBy().getId() : null)
                .referenceNumber(p.getReferenceNumber())
                .notes(p.getNotes())
                .caseId(p.getCaseReference() != null ? p.getCaseReference().getId() : null)
                .appointmentId(p.getAppointment() != null ? p.getAppointment().getId() : null)
                .isRefund(p.isRefund())
                .currency(p.getCurrency())
                .createdById(p.getCreatedBy() != null ? p.getCreatedBy().getId() : null)
                .updatedById(p.getUpdatedBy() != null ? p.getUpdatedBy().getId() : null)
                .createdAt(p.getCreatedAt())
                .updatedAt(p.getUpdatedAt())
                .build();
    }

    public PaymentLog toEntity(PaymentLogDto dto) {
        if (dto == null) return null;
        return PaymentLog.builder()
                .id(dto.getId())
                .payerType(dto.getPayerType())
                .payerId(dto.getPayerId())
                .amount(dto.getAmount())
                .paymentMethod(dto.getPaymentMethod())
                .transactionDate(dto.getTransactionDate())
                .referenceNumber(dto.getReferenceNumber())
                .notes(dto.getNotes())
                .isRefund(dto.isRefund())
                .currency(dto.getCurrency())
                .build();
    }
}

