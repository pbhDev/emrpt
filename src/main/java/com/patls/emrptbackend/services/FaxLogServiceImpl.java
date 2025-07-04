package com.patls.emrptbackend.services;


import com.patls.emrptbackend.dto.FaxLogDto;
import com.patls.emrptbackend.entities.FaxLog;
import com.patls.emrptbackend.mappers.FaxLogMapper;
import com.patls.emrptbackend.repositories.FaxLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FaxLogServiceImpl implements FaxLogService {

    private final FaxLogRepository faxLogRepository;
    private final FaxLogMapper faxLogMapper;

    @Override
    public FaxLogDto createFaxLog(FaxLogDto faxLogDto) {
        FaxLog faxLog = faxLogMapper.toEntity(faxLogDto);
        FaxLog saved = faxLogRepository.save(faxLog);
        return faxLogMapper.toDto(saved);
    }

    @Override
    public FaxLogDto updateFaxLog(UUID id, FaxLogDto faxLogDto) {
        FaxLog existing = faxLogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("FaxLog not found: " + id));
        FaxLog toUpdate = faxLogMapper.toEntity(faxLogDto);
        toUpdate.setId(existing.getId());
        FaxLog updated = faxLogRepository.save(toUpdate);
        return faxLogMapper.toDto(updated);
    }

    @Override
    public void deleteFaxLog(UUID id) {
        faxLogRepository.deleteById(id);
    }

    @Override
    public FaxLogDto getFaxLogById(UUID id) {
        FaxLog faxLog = faxLogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("FaxLog not found: " + id));
        return faxLogMapper.toDto(faxLog);
    }

    @Override
    public Page<FaxLogDto> getAllFaxes(Pageable pageable) {
        return faxLogRepository.findAll(pageable)
                .map(faxLogMapper::toDto);
    }

    @Override
    public Page<FaxLogDto> getFaxesByEmployee(UUID employeeId, Pageable pageable) {
        return faxLogRepository.findBySentById(employeeId, pageable)
                .map(faxLogMapper::toDto);
    }

    @Override
    public Page<FaxLogDto> getFaxesByStatus(String status, Pageable pageable) {
        return faxLogRepository.findByStatus(FaxLog.FaxStatus.valueOf(status), pageable)
                .map(faxLogMapper::toDto);
    }
}
