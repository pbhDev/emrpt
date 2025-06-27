package com.patls.emrpt.services;


import com.patls.emrpt.dto.CptCodeDto;
import com.patls.emrpt.entities.CptCode;
import com.patls.emrpt.mappers.CptCodeMapper;
import com.patls.emrpt.repositories.CptCodeRepository;
import com.patls.emrpt.services.CptCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CptCodeServiceImpl implements CptCodeService {

    private final CptCodeRepository repo;
    private final CptCodeMapper mapper;

    @Override
    public CptCodeDto createCptCode(CptCodeDto dto) {
        CptCode entity = mapper.toEntity(dto);
        CptCode saved = repo.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public CptCodeDto updateCptCode(UUID id, CptCodeDto dto) {
        CptCode existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CPT code not found: " + id));
        CptCode toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        CptCode updated = repo.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteCptCode(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public CptCodeDto getCptCodeById(UUID id) {
        CptCode e = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CPT code not found: " + id));
        return mapper.toDto(e);
    }

    @Override
    public CptCodeDto getCptCodeByCode(String code) {
        CptCode e = repo.findByCode(CptCode.CptCodeEnum.valueOf(code))
                .orElseThrow(() -> new IllegalArgumentException("CPT code not found: " + code));
        return mapper.toDto(e);
    }

    @Override
    public Page<CptCodeDto> getAllCptCodes(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<CptCodeDto> getCptCodesByCategory(String category, Pageable pageable) {
        return repo.findByCategory(category, pageable).map(mapper::toDto);
    }
}

