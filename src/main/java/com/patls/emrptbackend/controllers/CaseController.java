package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.CaseDto;
import com.patls.emrptbackend.entities.Case.CaseType;
import com.patls.emrptbackend.entities.Case.Status;
import com.patls.emrptbackend.services.CaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/cases")
@RequiredArgsConstructor
public class CaseController {

    private final CaseService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','PHYSICAL_THERAPIST','MANAGER' )")
    public ResponseEntity<CaseDto> create(@RequestBody CaseDto dto) {
        return ResponseEntity.ok(service.createCase(dto));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PHYSICAL_THERAPIST','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<CaseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getCaseById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','PHYSICAL_THERAPIST','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<CaseDto> update(
            @PathVariable UUID id,
            @RequestBody CaseDto dto
    ) {
        return ResponseEntity.ok(service.updateCase(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteCase(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','PHYSICAL_THERAPIST','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<Page<CaseDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllCases(pageable));
    }

    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyRole('ADMIN','PHYSICAL_THERAPIST','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<Page<CaseDto>> byPatient(
            @PathVariable UUID patientId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPatient(patientId, pageable));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<CaseDto>> byStatus(
            @PathVariable Status status, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByStatus(status, pageable));
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<CaseDto>> byType(
            @PathVariable CaseType type, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByType(type, pageable));
    }

    @GetMapping("/diagnosis/{code}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<CaseDto>> byDiagnosis(
            @PathVariable String code, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByDiagnosisCode(code, pageable));
    }
}

