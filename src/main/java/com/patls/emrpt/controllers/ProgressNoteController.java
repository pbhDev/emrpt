package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.ProgressNoteDto;
import com.patls.emrpt.services.ProgressNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/progress-notes")
@RequiredArgsConstructor
public class ProgressNoteController {

    private final ProgressNoteService service;

    @PostMapping
    public ResponseEntity<ProgressNoteDto> create(@RequestBody ProgressNoteDto dto) {
        return ResponseEntity.ok(service.createProgressNote(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProgressNoteDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getProgressNoteById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProgressNoteDto> update(
            @PathVariable UUID id,
            @RequestBody ProgressNoteDto dto
    ) {
        return ResponseEntity.ok(service.updateProgressNote(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteProgressNote(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<ProgressNoteDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllProgressNotes(pageable));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Page<ProgressNoteDto>> byPatient(
            @PathVariable UUID patientId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPatient(patientId, pageable));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<Page<ProgressNoteDto>> byEmployee(
            @PathVariable UUID employeeId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByEmployee(employeeId, pageable));
    }

    @GetMapping("/case/{caseId}")
    public ResponseEntity<Page<ProgressNoteDto>> byCase(
            @PathVariable UUID caseId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCase(caseId, pageable));
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<Page<ProgressNoteDto>> byAppointment(
            @PathVariable UUID appointmentId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByAppointment(appointmentId, pageable));
    }
}
