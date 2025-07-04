package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.PatientInsuranceDto;
import com.patls.emrptbackend.entities.PatientInsurance.InsuranceType;
import com.patls.emrptbackend.services.PatientInsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/patient-insurances")
@RequiredArgsConstructor
public class PatientInsuranceController {

    private final PatientInsuranceService service;

    // Only ADMIN or MANAGER may create insurance entries
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<PatientInsuranceDto> create(@RequestBody PatientInsuranceDto dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    // PTs, MANAGERs, and ADMINs can view any insurance record
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<PatientInsuranceDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // PTs, MANAGERs, and ADMINs can update any insurance record
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<PatientInsuranceDto> update(
            @PathVariable UUID id,
            @RequestBody PatientInsuranceDto dto
    ) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    // Only ADMIN or MANAGER may delete insurance records
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Only ADMIN or MANAGER may list all insurance entries
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<PatientInsuranceDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAll(pageable));
    }

    // PTs, MANAGERs, and ADMINs can list by patient
    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<Page<PatientInsuranceDto>> byPatient(
            @PathVariable UUID patientId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPatient(patientId, pageable));
    }

    // Only ADMIN or MANAGER may list by insurance provider
    @GetMapping("/insurance/{insuranceId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<PatientInsuranceDto>> byInsurance(
            @PathVariable UUID insuranceId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByInsurance(insuranceId, pageable));
    }

    // Only ADMIN or MANAGER may list by insurance type
    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<PatientInsuranceDto>> byType(
            @PathVariable InsuranceType type, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByType(type, pageable));
    }

    // Only ADMIN or MANAGER may list active insurance entries
    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<PatientInsuranceDto>> active(Pageable pageable) {
        return ResponseEntity.ok(service.getActive(pageable));
    }
}
