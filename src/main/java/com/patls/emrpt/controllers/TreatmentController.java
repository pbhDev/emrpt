package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.TreatmentDto;
import com.patls.emrpt.entities.Treatment.Status;
import com.patls.emrpt.entities.Treatment.TreatmentType;
import com.patls.emrpt.services.TreatmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/treatments")
@RequiredArgsConstructor
public class TreatmentController {

    private final TreatmentService service;

    @PostMapping
    public ResponseEntity<TreatmentDto> create(@RequestBody TreatmentDto dto) {
        return ResponseEntity.ok(service.createTreatment(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TreatmentDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getTreatmentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TreatmentDto> update(
            @PathVariable UUID id,
            @RequestBody TreatmentDto dto
    ) {
        return ResponseEntity.ok(service.updateTreatment(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteTreatment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<TreatmentDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllTreatments(pageable));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Page<TreatmentDto>> byPatient(
            @PathVariable UUID patientId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPatient(patientId, pageable));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<Page<TreatmentDto>> byEmployee(
            @PathVariable UUID employeeId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByEmployee(employeeId, pageable));
    }

    @GetMapping("/case/{caseId}")
    public ResponseEntity<Page<TreatmentDto>> byCase(
            @PathVariable UUID caseId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCase(caseId, pageable));
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<Page<TreatmentDto>> byAppointment(
            @PathVariable UUID appointmentId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByAppointment(appointmentId, pageable));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<TreatmentDto>> byStatus(
            @PathVariable Status status,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByStatus(status, pageable));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<Page<TreatmentDto>> byType(
            @PathVariable TreatmentType type,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByType(type, pageable));
    }
}

