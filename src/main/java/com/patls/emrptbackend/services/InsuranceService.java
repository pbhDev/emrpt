package com.patls.emrptbackend.services;


import com.patls.emrptbackend.dto.InsuranceDto;
import com.patls.emrptbackend.entities.Insurance.InsuranceType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface InsuranceService {
    InsuranceDto createInsurance(InsuranceDto dto);
    InsuranceDto updateInsurance(UUID id, InsuranceDto dto);
    void deleteInsurance(UUID id);
    InsuranceDto getInsuranceById(UUID id);
    Page<InsuranceDto> getAllInsurances(Pageable pageable);
    Page<InsuranceDto> getActiveInsurances(Pageable pageable);
    Page<InsuranceDto> getByType(InsuranceType type, Pageable pageable);
    Page<InsuranceDto> searchByName(String name, Pageable pageable);
}

