package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.InsuranceDto;
import com.patls.emrpt.dto.PatientDto;
import com.patls.emrpt.entities.Patient;
import com.patls.emrpt.entities.Patient.Status;
import com.patls.emrpt.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth/dashboard/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    // Only ADMIN or MANAGER can create patients
    @PostMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','STAFF','PHYSICAL_THERAPIST')")
    public ResponseEntity<PatientDto> createPatient(@RequestBody PatientDto dto) {
        System.out.println("Physician Name: "+dto.getPhysicianLastName());
        return ResponseEntity.ok(patientService.createPatient(dto));
    }

//    @GetMapping("/search")
//    public ResponseEntity<List<PatientDto>> search(
//            @RequestParam(required = false) String firstName,
//            @RequestParam(required = false) String lastName,
//            @RequestParam(required = false) String dob
//    ) {
//        String name = firstName + lastName;
//        List<PatientDto> matchingPatients = patientService.search(firstName, lastName, dob);
//        return ResponseEntity.ok(matchingPatients);
//    }

    // In /emrpt/src/main/java/com/patls/emrpt/controllers/PatientController.java

//    @GetMapping("/search")
//    public ResponseEntity<List<PatientDto>> search(
//            @RequestParam(required = false) String firstName,
//            @RequestParam(required = false) String lastName,
//            @RequestParam(required = false) String dob
//    ) {
//        // Check if the user wants to list all patients using a wildcard
//        if ("*".equals(firstName) || "*".equals(lastName)) {
//            // SECURITY & PERFORMANCE WARNING: See analysis below.
//            // This fetches all patients without pagination.
//            Page<PatientDto> allPatientsPage = patientService.getAllPatients(Pageable.unpaged());
//            return ResponseEntity.ok(allPatientsPage.getContent());
//        }
//
//        // The original search logic remains for other cases
//        List<PatientDto> matchingPatients = patientService.search(firstName, lastName, dob);
//        return ResponseEntity.ok(matchingPatients);
//    }

    @GetMapping("/search")
    public ResponseEntity<List<PatientDto>> search(
            // FIX: Combined firstName and lastName into a single 'name' parameter
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String dob
    ) {
        // FIX: Wildcard check now uses the 'name' parameter
        if ("*".equals(name)) {
            Page<PatientDto> allPatientsPage = patientService.getAllPatients(Pageable.unpaged());
            return ResponseEntity.ok(allPatientsPage.getContent());
        }

        // FIX: Pass the new 'name' parameter to the service
        List<PatientDto> matchingPatients = patientService.search(name, dob);
        return ResponseEntity.ok(matchingPatients);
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
