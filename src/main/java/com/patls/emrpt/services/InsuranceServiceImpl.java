package com.patls.emrpt.services;


import com.patls.emrpt.dto.InsuranceDto;
import com.patls.emrpt.entities.Insurance;
import com.patls.emrpt.entities.Insurance.InsuranceType;
import com.patls.emrpt.mappers.InsuranceMapper;
import com.patls.emrpt.repositories.InsuranceRepository;
import com.patls.emrpt.services.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InsuranceServiceImpl implements InsuranceService {

    private final InsuranceRepository repo;
    private final InsuranceMapper mapper;

    @Override
    public InsuranceDto createInsurance(InsuranceDto dto) {
        Insurance ins = mapper.toEntity(dto);
        Insurance saved = repo.save(ins);
        return mapper.toDto(saved);
    }

    @Override
    public InsuranceDto updateInsurance(UUID id, InsuranceDto dto) {
        Insurance existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Insurance not found: " + id));
        Insurance toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        Insurance updated = repo.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteInsurance(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public InsuranceDto getInsuranceById(UUID id) {
        Insurance ins = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Insurance not found: " + id));
        return mapper.toDto(ins);
    }

    @Override
    public Page<InsuranceDto> getAllInsurances(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<InsuranceDto> getActiveInsurances(Pageable pageable) {
        return repo.findByIsActiveTrue(pageable).map(mapper::toDto);
    }

    @Override
    public Page<InsuranceDto> getByType(InsuranceType type, Pageable pageable) {
        return repo.findByInsuranceType(type, pageable).map(mapper::toDto);
    }

    @Override
    public Page<InsuranceDto> searchByName(String name, Pageable pageable) {
        return repo.findByNameContainingIgnoreCase(name, pageable).map(mapper::toDto);
    }
}

