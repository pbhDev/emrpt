package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.CptCodeDto;
import com.patls.emrptbackend.services.CptCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/cpt-codes")
@RequiredArgsConstructor
public class CptCodeController {

    private final CptCodeService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<CptCodeDto> create(@RequestBody CptCodeDto dto) {
        return ResponseEntity.ok(service.createCptCode(dto));
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<CptCodeDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getCptCodeById(id));
    }

    @GetMapping("/code/{code}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<CptCodeDto> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(service.getCptCodeByCode(code));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<CptCodeDto> update(
            @PathVariable UUID id,
            @RequestBody CptCodeDto dto
    ) {
        return ResponseEntity.ok(service.updateCptCode(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','BILLING_STAFF' )")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteCptCode(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<CptCodeDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllCptCodes(pageable));
    }

    @GetMapping("/category/{category}")
    @PreAuthorize("isAuthenticated() and !hasRole('OTHER')")
    public ResponseEntity<Page<CptCodeDto>> byCategory(
            @PathVariable String category, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getCptCodesByCategory(category, pageable));
    }
}

