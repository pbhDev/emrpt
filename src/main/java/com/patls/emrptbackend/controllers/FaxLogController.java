package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.FaxLogDto;
import com.patls.emrptbackend.services.FaxLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/faxes")
@RequiredArgsConstructor
public class FaxLogController {

    private final FaxLogService faxLogService;

    @PostMapping
    public ResponseEntity<FaxLogDto> createFax(@RequestBody FaxLogDto faxLogDto) {
        FaxLogDto created = faxLogService.createFaxLog(faxLogDto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FaxLogDto> getFaxById(@PathVariable UUID id) {
        FaxLogDto dto = faxLogService.getFaxLogById(id);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FaxLogDto> updateFax(
            @PathVariable UUID id,
            @RequestBody FaxLogDto faxLogDto
    ) {
        FaxLogDto updated = faxLogService.updateFaxLog(id, faxLogDto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFax(@PathVariable UUID id) {
        faxLogService.deleteFaxLog(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<FaxLogDto>> listAllFaxes(Pageable pageable) {
        Page<FaxLogDto> page = faxLogService.getAllFaxes(pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<Page<FaxLogDto>> listByEmployee(
            @PathVariable UUID employeeId,
            Pageable pageable
    ) {
        Page<FaxLogDto> page = faxLogService.getFaxesByEmployee(employeeId, pageable);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<FaxLogDto>> listByStatus(
            @PathVariable String status,
            Pageable pageable
    ) {
        Page<FaxLogDto> page = faxLogService.getFaxesByStatus(status, pageable);
        return ResponseEntity.ok(page);
    }
}

