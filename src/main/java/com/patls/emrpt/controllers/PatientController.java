package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.PatientDto;
import com.patls.emrpt.entities.Patient.Status;
import com.patls.emrpt.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<PatientDto> createPatient(@RequestBody PatientDto dto) {
        return ResponseEntity.ok(patientService.createPatient(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientDto> getPatientById(@PathVariable UUID id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientDto> updatePatient(
            @PathVariable UUID id,
            @RequestBody PatientDto dto
    ) {
        return ResponseEntity.ok(patientService.updatePatient(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<PatientDto>> listAllPatients(Pageable pageable) {
        return ResponseEntity.ok(patientService.getAllPatients(pageable));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<PatientDto>> listByStatus(
            @PathVariable Status status,
            Pageable pageable
    ) {
        return ResponseEntity.ok(patientService.getPatientsByStatus(status, pageable));
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<Page<PatientDto>> listByCity(
            @PathVariable String city,
            Pageable pageable
    ) {
        return ResponseEntity.ok(patientService.getPatientsByCity(city, pageable));
    }
}

