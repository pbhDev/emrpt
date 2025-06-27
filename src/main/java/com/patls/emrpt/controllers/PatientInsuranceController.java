package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.PatientInsuranceDto;
import com.patls.emrpt.entities.PatientInsurance.InsuranceType;
import com.patls.emrpt.services.PatientInsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/patient-insurances")
@RequiredArgsConstructor
public class PatientInsuranceController {

    private final PatientInsuranceService service;

    @PostMapping
    public ResponseEntity<PatientInsuranceDto> create(@RequestBody PatientInsuranceDto dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientInsuranceDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientInsuranceDto> update(
            @PathVariable UUID id,
            @RequestBody PatientInsuranceDto dto
    ) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<PatientInsuranceDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAll(pageable));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Page<PatientInsuranceDto>> byPatient(
            @PathVariable UUID patientId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPatient(patientId, pageable));
    }

    @GetMapping("/insurance/{insuranceId}")
    public ResponseEntity<Page<PatientInsuranceDto>> byInsurance(
            @PathVariable UUID insuranceId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByInsurance(insuranceId, pageable));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<Page<PatientInsuranceDto>> byType(
            @PathVariable InsuranceType type, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByType(type, pageable));
    }

    @GetMapping("/active")
    public ResponseEntity<Page<PatientInsuranceDto>> active(Pageable pageable) {
        return ResponseEntity.ok(service.getActive(pageable));
    }
}

