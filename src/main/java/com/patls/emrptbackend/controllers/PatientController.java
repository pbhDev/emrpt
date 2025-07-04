package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.PatientDto;
import com.patls.emrptbackend.entities.Patient.Status;
import com.patls.emrptbackend.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    // Only ADMIN or MANAGER can create patients
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<PatientDto> createPatient(@RequestBody PatientDto dto) {
        return ResponseEntity.ok(patientService.createPatient(dto));
    }

    // PTs, MANAGERs, and ADMINs can view a patient by ID
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<PatientDto> getPatientById(@PathVariable UUID id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    // PTs, MANAGERs, and ADMINs can update a patient
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<PatientDto> updatePatient(
            @PathVariable UUID id,
            @RequestBody PatientDto dto
    ) {
        return ResponseEntity.ok(patientService.updatePatient(id, dto));
    }

    // Only ADMIN or MANAGER can delete patients
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    // Only ADMIN or MANAGER can list all patients
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<PatientDto>> listAllPatients(Pageable pageable) {
        return ResponseEntity.ok(patientService.getAllPatients(pageable));
    }

    // Only ADMIN or MANAGER can list by status
    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<PatientDto>> listByStatus(
            @PathVariable Status status,
            Pageable pageable
    ) {
        return ResponseEntity.ok(patientService.getPatientsByStatus(status, pageable));
    }

    // Only ADMIN or MANAGER can list by city
    @GetMapping("/city/{city}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<PatientDto>> listByCity(
            @PathVariable String city,
            Pageable pageable
    ) {
        return ResponseEntity.ok(patientService.getPatientsByCity(city, pageable));
    }
}
