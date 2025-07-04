package com.patls.emrptbackend.services;

import com.patls.emrptbackend.dto.FaxLogDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface FaxLogService {
    FaxLogDto createFaxLog(FaxLogDto faxLogDto);
    FaxLogDto updateFaxLog(UUID id, FaxLogDto faxLogDto);
    void deleteFaxLog(UUID id);
    FaxLogDto getFaxLogById(UUID id);
    Page<FaxLogDto> getAllFaxes(Pageable pageable);
    Page<FaxLogDto> getFaxesByEmployee(UUID employeeId, Pageable pageable);
    Page<FaxLogDto> getFaxesByStatus(String status, Pageable pageable);
}