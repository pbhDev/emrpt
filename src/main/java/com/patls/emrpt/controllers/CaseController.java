package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.CaseDto;
import com.patls.emrpt.entities.Case.CaseType;
import com.patls.emrpt.entities.Case.Status;
import com.patls.emrpt.services.CaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/cases")
@RequiredArgsConstructor
public class CaseController {

    private final CaseService service;

    @PostMapping
    public ResponseEntity<CaseDto> create(@RequestBody CaseDto dto) {
        return ResponseEntity.ok(service.createCase(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CaseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getCaseById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CaseDto> update(
            @PathVariable UUID id,
            @RequestBody CaseDto dto
    ) {
        return ResponseEntity.ok(service.updateCase(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteCase(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<CaseDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllCases(pageable));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Page<CaseDto>> byPatient(
            @PathVariable UUID patientId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPatient(patientId, pageable));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<CaseDto>> byStatus(
            @PathVariable Status status, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByStatus(status, pageable));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<Page<CaseDto>> byType(
            @PathVariable CaseType type, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByType(type, pageable));
    }

    @GetMapping("/diagnosis/{code}")
    public ResponseEntity<Page<CaseDto>> byDiagnosis(
            @PathVariable String code, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByDiagnosisCode(code, pageable));
    }
}

