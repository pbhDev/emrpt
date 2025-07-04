package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.TreatmentDto;
import com.patls.emrptbackend.entities.Treatment.Status;
import com.patls.emrptbackend.entities.Treatment.TreatmentType;
import com.patls.emrptbackend.services.TreatmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/treatments")
@RequiredArgsConstructor
public class TreatmentController {

    private final TreatmentService service;

    // PTs, MANAGERs, and ADMINs may create treatments
    @PostMapping
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<TreatmentDto> create(@RequestBody TreatmentDto dto) {
        return ResponseEntity.ok(service.createTreatment(dto));
    }

    // PTs, MANAGERs, and ADMINs may view any treatment
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<TreatmentDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getTreatmentById(id));
    }

    // PTs, MANAGERs, and ADMINs may update treatments
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<TreatmentDto> update(
            @PathVariable UUID id,
            @RequestBody TreatmentDto dto
    ) {
        return ResponseEntity.ok(service.updateTreatment(id, dto));
    }

    // Only ADMIN or MANAGER may delete treatments
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteTreatment(id);
        return ResponseEntity.noContent().build();
    }

    // Only ADMIN or MANAGER may list all treatments
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<TreatmentDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllTreatments(pageable));
    }

    // PTs, MANAGERs, and ADMINs may list by patient
    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<Page<TreatmentDto>> byPatient(
            @PathVariable UUID patientId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPatient(patientId, pageable));
    }

    // PTs may view their own treatments; MANAGERs/ADMINs may view all
    @GetMapping("/employee/{employeeId}")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN') or #employeeId == authentication.principal.id")
    public ResponseEntity<Page<TreatmentDto>> byEmployee(
            @PathVariable UUID employeeId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByEmployee(employeeId, pageable));
    }

    // PTs, MANAGERs, and ADMINs may list by case
    @GetMapping("/case/{caseId}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<Page<TreatmentDto>> byCase(
            @PathVariable UUID caseId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCase(caseId, pageable));
    }

    // PTs, MANAGERs, and ADMINs may list by appointment
    @GetMapping("/appointment/{appointmentId}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<Page<TreatmentDto>> byAppointment(
            @PathVariable UUID appointmentId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByAppointment(appointmentId, pageable));
    }

    // PTs, MANAGERs, and ADMINs may list by status
    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<Page<TreatmentDto>> byStatus(
            @PathVariable Status status,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByStatus(status, pageable));
    }

    // PTs, MANAGERs, and ADMINs may list by type
    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<Page<TreatmentDto>> byType(
            @PathVariable TreatmentType type,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByType(type, pageable));
    }
}
