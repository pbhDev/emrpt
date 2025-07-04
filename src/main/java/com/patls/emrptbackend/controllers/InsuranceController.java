package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.InsuranceDto;
import com.patls.emrptbackend.entities.Insurance.InsuranceType;
import com.patls.emrptbackend.services.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/insurances")
@RequiredArgsConstructor
public class InsuranceController {

    private final InsuranceService service;

    @PostMapping
    public ResponseEntity<InsuranceDto> create(@RequestBody InsuranceDto dto) {
        return ResponseEntity.ok(service.createInsurance(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InsuranceDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getInsuranceById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InsuranceDto> update(
            @PathVariable UUID id,
            @RequestBody InsuranceDto dto
    ) {
        return ResponseEntity.ok(service.updateInsurance(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteInsurance(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<InsuranceDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllInsurances(pageable));
    }

    @GetMapping("/active")
    public ResponseEntity<Page<InsuranceDto>> active(Pageable pageable) {
        return ResponseEntity.ok(service.getActiveInsurances(pageable));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<Page<InsuranceDto>> byType(
            @PathVariable InsuranceType type, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByType(type, pageable));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<InsuranceDto>> search(
            @RequestParam String name, Pageable pageable
    ) {
        return ResponseEntity.ok(service.searchByName(name, pageable));
    }
}

