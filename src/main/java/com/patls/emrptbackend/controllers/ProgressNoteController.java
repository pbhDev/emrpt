package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.ProgressNoteDto;
import com.patls.emrptbackend.services.ProgressNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/progress-notes")
@RequiredArgsConstructor
public class ProgressNoteController {

    private final ProgressNoteService service;

    // Only PTs, MANAGERs, and ADMINs may create progress notes
    @PostMapping
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<ProgressNoteDto> create(@RequestBody ProgressNoteDto dto) {
        return ResponseEntity.ok(service.createProgressNote(dto));
    }

    // Only PTs, MANAGERs, and ADMINs may view a note
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<ProgressNoteDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getProgressNoteById(id));
    }

    // Only the note's author (employee) or MANAGER/ADMIN may update
    @PutMapping("/{id}")
    @PreAuthorize(
            "hasAnyRole('MANAGER','ADMIN') or " +
                    "@progressNoteService.getProgressNoteById(#id).employeeId == principal.id"
    )
    public ResponseEntity<ProgressNoteDto> update(
            @PathVariable UUID id,
            @RequestBody ProgressNoteDto dto
    ) {
        return ResponseEntity.ok(service.updateProgressNote(id, dto));
    }

    // Only ADMIN or MANAGER may delete notes
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteProgressNote(id);
        return ResponseEntity.noContent().build();
    }

    // Only ADMIN or MANAGER may list all notes
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<ProgressNoteDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllProgressNotes(pageable));
    }

    // PTs, MANAGERs, and ADMINs may list by patient
    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<Page<ProgressNoteDto>> byPatient(
            @PathVariable UUID patientId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPatient(patientId, pageable));
    }

    // PTs may view their own notes; MANAGERs/ADMINs may view all
    @GetMapping("/employee/{employeeId}")
    @PreAuthorize(
            "hasAnyRole('MANAGER','ADMIN') or #employeeId == authentication.principal.id"
    )
    public ResponseEntity<Page<ProgressNoteDto>> byEmployee(
            @PathVariable UUID employeeId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByEmployee(employeeId, pageable));
    }

    // PTs, MANAGERs, and ADMINs may list by case
    @GetMapping("/case/{caseId}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<Page<ProgressNoteDto>> byCase(
            @PathVariable UUID caseId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCase(caseId, pageable));
    }

    // PTs, MANAGERs, and ADMINs may list by appointment
    @GetMapping("/appointment/{appointmentId}")
    @PreAuthorize("hasAnyRole('PHYSICAL_THERAPIST','MANAGER','ADMIN')")
    public ResponseEntity<Page<ProgressNoteDto>> byAppointment(
            @PathVariable UUID appointmentId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByAppointment(appointmentId, pageable));
    }
}
