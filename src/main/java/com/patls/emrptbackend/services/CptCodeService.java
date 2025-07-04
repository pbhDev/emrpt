package com.patls.emrptbackend.services;


import com.patls.emrptbackend.dto.CptCodeDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CptCodeService {
    CptCodeDto createCptCode(CptCodeDto dto);
    CptCodeDto updateCptCode(UUID id, CptCodeDto dto);
    void deleteCptCode(UUID id);
    CptCodeDto getCptCodeById(UUID id);
    CptCodeDto getCptCodeByCode(String code);
    Page<CptCodeDto> getAllCptCodes(Pageable pageable);
    Page<CptCodeDto> getCptCodesByCategory(String category, Pageable pageable);
}

