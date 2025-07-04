package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.BillingRecordDto;
import com.patls.emrptbackend.entities.BillingRecord.Status;
import com.patls.emrptbackend.entities.CptCode.CptCodeEnum;
import com.patls.emrptbackend.services.BillingRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/billing-records")
@RequiredArgsConstructor
public class BillingRecordController {

    private final BillingRecordService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<BillingRecordDto> create(@RequestBody BillingRecordDto dto) {
        return ResponseEntity.ok(service.createBillingRecord(dto));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','BILLING_STAFF', 'PATIENT' )")
    public ResponseEntity<BillingRecordDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getBillingRecordById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<BillingRecordDto> update(
            @PathVariable UUID id,
            @RequestBody BillingRecordDto dto
    ) {
        return ResponseEntity.ok(service.updateBillingRecord(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteBillingRecord(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PHYSICAL_THERAPIST','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<Page<BillingRecordDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllBillingRecords(pageable));
    }

    @GetMapping("/patient/{patientId}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<BillingRecordDto>> byPatient(
            @PathVariable UUID patientId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPatient(patientId, pageable));
    }

    @GetMapping("/treatment/{treatmentId}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<BillingRecordDto>> byTreatment(
            @PathVariable UUID treatmentId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByTreatment(treatmentId, pageable));
    }

    @GetMapping("/case/{caseId}")
    @PreAuthorize("hasAnyRole('ADMIN','PHYSICAL_THERAPIST','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<Page<BillingRecordDto>> byCase(
            @PathVariable UUID caseId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCase(caseId, pageable));
    }

    @GetMapping("/appointment/{appointmentId}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<BillingRecordDto>> byAppointment(
            @PathVariable UUID appointmentId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByAppointment(appointmentId, pageable));
    }

    @GetMapping("/cpt-code/{cptCode}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<BillingRecordDto>> byCptCode(
            @PathVariable CptCodeEnum cptCode, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCptCode(cptCode, pageable));
    }

    @GetMapping("/insurance/{insuranceId}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<BillingRecordDto>> byInsurance(
            @PathVariable UUID insuranceId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByInsurance(insuranceId, pageable));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<BillingRecordDto>> byStatus(
            @PathVariable Status status, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByStatus(status, pageable));
    }
}

