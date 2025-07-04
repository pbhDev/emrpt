package com.patls.emrptbackend.services;


import com.patls.emrptbackend.dto.PaymentLogDto;
import com.patls.emrptbackend.entities.PaymentLog.PayerType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface PaymentLogService {
    PaymentLogDto createPaymentLog(PaymentLogDto dto);
    PaymentLogDto updatePaymentLog(UUID id, PaymentLogDto dto);
    void deletePaymentLog(UUID id);
    PaymentLogDto getPaymentLogById(UUID id);
    Page<PaymentLogDto> getAllPaymentLogs(Pageable pageable);
    Page<PaymentLogDto> getByPayerType(PayerType payerType, Pageable pageable);
    Page<PaymentLogDto> getByReceivedBy(UUID receivedById, Pageable pageable);
    Page<PaymentLogDto> getByBillingRecord(UUID billingRecordId, Pageable pageable);
    Page<PaymentLogDto> getByCase(UUID caseId, Pageable pageable);
    Page<PaymentLogDto> getByAppointment(UUID appointmentId, Pageable pageable);
    Page<PaymentLogDto> getRefunds(Pageable pageable);
    Page<PaymentLogDto> getByCurrency(String currency, Pageable pageable);
}

