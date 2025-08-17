package com.patls.emrpt.services;


import com.patls.emrpt.dto.InsuranceDto;
import com.patls.emrpt.entities.Insurance.InsuranceType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface InsuranceService {
    InsuranceDto createInsurance(InsuranceDto dto);
    InsuranceDto updateInsurance(UUID id, InsuranceDto dto);
    void deleteInsurance(UUID id);
    InsuranceDto getInsuranceById(UUID id);
    List<InsuranceDto> getAllInsurances();
    //Page<InsuranceDto> getAllInsurances(Pageable pageable);
    Page<InsuranceDto> getActiveInsurances(Pageable pageable);
    Page<InsuranceDto> getByType(InsuranceType type, Pageable pageable);
    //Page<InsuranceDto> searchByName(String name, Pageable pageable);
    List<InsuranceDto> searchByName(String name);
}

