package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.InsuranceDto;
import com.patls.emrpt.entities.Insurance.InsuranceType;
import com.patls.emrpt.services.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth/dashboard/insurance")
@RequiredArgsConstructor
public class InsuranceController {

    private final InsuranceService service;

    @PostMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<InsuranceDto> create(@RequestBody InsuranceDto dto) {
        System.out.println("Name received: "+ dto.getName());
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

//    @GetMapping
//    public ResponseEntity<Page<InsuranceDto>> list(Pageable pageable) {
//        return ResponseEntity.ok(service.getAllInsurances(pageable));
//    }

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
    public ResponseEntity<List<InsuranceDto>> search(@RequestParam String name) {
        List<InsuranceDto> matchingInsurances = service.searchByName(name);
        return ResponseEntity.ok(matchingInsurances);
    }

//    @GetMapping("/search")
//    public ResponseEntity<Page<InsuranceDto>> search(
//            @RequestParam String name, Pageable pageable
//    ) {
//        System.out.println("Name received: "+ name);
//        return ResponseEntity.ok(service.searchByName(name, pageable));
//    }

//    @GetMapping("/all")
//    //@PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
//    public ResponseEntity<Page<InsuranceDto>> getAllInsurances(Pageable pageable) {
//        return ResponseEntity.ok(service.getAllInsurances(pageable));
//    }

    @GetMapping("/all")
//@PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<List<InsuranceDto>> getAllInsurances() {
        List<InsuranceDto> allInsurances = service.getAllInsurances();
        return ResponseEntity.ok(allInsurances);
    }
}

