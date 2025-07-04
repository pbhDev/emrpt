package com.patls.emrptbackend.mappers;

import com.patls.emrptbackend.dto.InsuranceDto;
import com.patls.emrptbackend.entities.Insurance;
import org.springframework.stereotype.Component;

@Component
public class InsuranceMapper {

    public InsuranceDto toDto(Insurance ins) {
        if (ins == null) return null;
        return InsuranceDto.builder()
                .id(ins.getId())
                .name(ins.getName())
                .planName(ins.getPlanName())
                .insuranceType(ins.getInsuranceType())
                .payerId(ins.getPayerId())
                .authorizationRequired(ins.isAuthorizationRequired())
                .claimsEmail(ins.getClaimsEmail())
                .phoneNumber(ins.getPhoneNumber())
                .faxNumber(ins.getFaxNumber())
                .website(ins.getWebsite())
                .addressLine1(ins.getAddressLine1())
                .addressLine2(ins.getAddressLine2())
                .city(ins.getCity())
                .state(ins.getState())
                .zipCode(ins.getZipCode())
                .country(ins.getCountry())
                .notes(ins.getNotes())
                .isActive(ins.isActive())
                .createdAt(ins.getCreatedAt())
                .updatedAt(ins.getUpdatedAt())
                .build();
    }

    public Insurance toEntity(InsuranceDto dto) {
        if (dto == null) return null;
        return Insurance.builder()
                .id(dto.getId())
                .name(dto.getName())
                .planName(dto.getPlanName())
                .insuranceType(dto.getInsuranceType())
                .payerId(dto.getPayerId())
                .authorizationRequired(dto.isAuthorizationRequired())
                .claimsEmail(dto.getClaimsEmail())
                .phoneNumber(dto.getPhoneNumber())
                .faxNumber(dto.getFaxNumber())
                .website(dto.getWebsite())
                .addressLine1(dto.getAddressLine1())
                .addressLine2(dto.getAddressLine2())
                .city(dto.getCity())
                .state(dto.getState())
                .zipCode(dto.getZipCode())
                .country(dto.getCountry())
                .notes(dto.getNotes())
                .isActive(dto.isActive())
                .build();
    }
}

