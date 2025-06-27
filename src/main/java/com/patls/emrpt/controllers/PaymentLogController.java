package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.PaymentLogDto;
import com.patls.emrpt.entities.PaymentLog.PayerType;
import com.patls.emrpt.services.PaymentLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/payment-logs")
@RequiredArgsConstructor
public class PaymentLogController {

    private final PaymentLogService service;

    @PostMapping
    public ResponseEntity<PaymentLogDto> create(@RequestBody PaymentLogDto dto) {
        return ResponseEntity.ok(service.createPaymentLog(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentLogDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getPaymentLogById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentLogDto> update(
            @PathVariable UUID id,
            @RequestBody PaymentLogDto dto
    ) {
        return ResponseEntity.ok(service.updatePaymentLog(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deletePaymentLog(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<PaymentLogDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllPaymentLogs(pageable));
    }

    @GetMapping("/payer-type/{payerType}")
    public ResponseEntity<Page<PaymentLogDto>> byPayerType(
            @PathVariable PayerType payerType, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPayerType(payerType, pageable));
    }

    @GetMapping("/received-by/{employeeId}")
    public ResponseEntity<Page<PaymentLogDto>> byReceivedBy(
            @PathVariable UUID employeeId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByReceivedBy(employeeId, pageable));
    }

    @GetMapping("/billing-record/{billingRecordId}")
    public ResponseEntity<Page<PaymentLogDto>> byBillingRecord(
            @PathVariable UUID billingRecordId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByBillingRecord(billingRecordId, pageable));
    }

    @GetMapping("/case/{caseId}")
    public ResponseEntity<Page<PaymentLogDto>> byCase(
            @PathVariable UUID caseId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCase(caseId, pageable));
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<Page<PaymentLogDto>> byAppointment(
            @PathVariable UUID appointmentId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByAppointment(appointmentId, pageable));
    }

    @GetMapping("/refunds")
    public ResponseEntity<Page<PaymentLogDto>> refunds(Pageable pageable) {
        return ResponseEntity.ok(service.getRefunds(pageable));
    }

    @GetMapping("/currency/{currency}")
    public ResponseEntity<Page<PaymentLogDto>> byCurrency(
            @PathVariable String currency, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCurrency(currency, pageable));
    }
}

