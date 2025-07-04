package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.DocumentDto;
import com.patls.emrptbackend.entities.Document.DocumentType;
import com.patls.emrptbackend.services.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
public class DocumentController {

    private final DocumentService service;

    @PostMapping
    public ResponseEntity<DocumentDto> create(@RequestBody DocumentDto dto) {
        return ResponseEntity.ok(service.createDocument(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getDocumentById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated() and !hasAnyRole('OTHER','PATIENT')")
    public ResponseEntity<DocumentDto> update(
            @PathVariable UUID id,
            @RequestBody DocumentDto dto
    ) {
        return ResponseEntity.ok(service.updateDocument(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteDocument(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<DocumentDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllDocuments(pageable));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Page<DocumentDto>> byPatient(
            @PathVariable UUID patientId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByPatient(patientId, pageable));
    }

    @GetMapping("/uploader/{employeeId}")
    public ResponseEntity<Page<DocumentDto>> byUploader(
            @PathVariable UUID employeeId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByUploader(employeeId, pageable));
    }

    @GetMapping("/case/{caseId}")
    public ResponseEntity<Page<DocumentDto>> byCase(
            @PathVariable UUID caseId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByCase(caseId, pageable));
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<Page<DocumentDto>> byAppointment(
            @PathVariable UUID appointmentId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByAppointment(appointmentId, pageable));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<Page<DocumentDto>> byType(
            @PathVariable DocumentType type, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByType(type, pageable));
    }
}

