package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.PaymentLogDto;
import com.patls.emrptbackend.services.PaymentLogService;
import com.patls.emrptbackend.entities.PaymentLog.PayerType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/payment-logs")
@RequiredArgsConstructor
public class PaymentLogController {

    private final PaymentLogService service;

    // Only ADMIN, MANAGER, or BILLING_STAFF may create payment logs
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF')")
    public ResponseEntity<PaymentLogDto> create(@RequestBody PaymentLogDto dto) {
        return ResponseEntity.ok(service.createPaymentLog(dto));
    }

    // Only ADMIN, MANAGER, or BILLING_STAFF may view a payment log
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF')")
    public ResponseEntity<PaymentLogDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getPaymentLogById(id));
    }

    // Only ADMIN, MANAGER, or BILLING_STAFF may update payment logs
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF')")
    public ResponseEntity<PaymentLogDto> update(
            @PathVariable UUID id,
            @RequestBody PaymentLogDto dto
    ) {
        return ResponseEntity.ok(service.updatePaymentLog(id, dto));
    }

    // Only ADMIN or MANAGER may delete payment logs
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deletePaymentLog(id);
        return ResponseEntity.noContent().build();
    }

    // Only ADMIN, MANAGER, or BILLING_STAFF may list all payment logs
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF')")
    public ResponseEntity<Page<PaymentLogDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllPaymentLogs(pageable));
    }

    // Only ADMIN, MANAGER, or BILLING_STAFF may filter by payer type
    @GetMapping("/payer-type/{payerType}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF')")
    public ResponseEntity<Page<PaymentLogDto>> byPayerType(
            @PathVariable PayerType payerType, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPayerType(payerType, pageable));
    }

    // Only ADMIN, MANAGER, or BILLING_STAFF may filter by receiver
    @GetMapping("/received-by/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF')")
    public ResponseEntity<Page<PaymentLogDto>> byReceivedBy(
            @PathVariable UUID employeeId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByReceivedBy(employeeId, pageable));
    }

    // Only ADMIN or MANAGER may filter by billing record
    @GetMapping("/billing-record/{billingRecordId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<PaymentLogDto>> byBillingRecord(
            @PathVariable UUID billingRecordId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByBillingRecord(billingRecordId, pageable));
    }

    // Only ADMIN or MANAGER may filter by case
    @GetMapping("/case/{caseId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<PaymentLogDto>> byCase(
            @PathVariable UUID caseId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCase(caseId, pageable));
    }

    // Only ADMIN, MANAGER, or BILLING_STAFF may filter by appointment
    @GetMapping("/appointment/{appointmentId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF')")
    public ResponseEntity<Page<PaymentLogDto>> byAppointment(
            @PathVariable UUID appointmentId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByAppointment(appointmentId, pageable));
    }

    // Only ADMIN, MANAGER, or BILLING_STAFF may view refunds
    @GetMapping("/refunds")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF')")
    public ResponseEntity<Page<PaymentLogDto>> refunds(Pageable pageable) {
        return ResponseEntity.ok(service.getRefunds(pageable));
    }

    // Only ADMIN, MANAGER, or BILLING_STAFF may filter by currency
    @GetMapping("/currency/{currency}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF')")
    public ResponseEntity<Page<PaymentLogDto>> byCurrency(
            @PathVariable String currency, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCurrency(currency, pageable));
    }
}
