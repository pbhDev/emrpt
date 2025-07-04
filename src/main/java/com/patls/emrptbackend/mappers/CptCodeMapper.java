package com.patls.emrptbackend.mappers;


import com.patls.emrptbackend.dto.CptCodeDto;
import com.patls.emrptbackend.entities.CptCode;
import org.springframework.stereotype.Component;

@Component
public class CptCodeMapper {

    public CptCodeDto toDto(CptCode entity) {
        if (entity == null) return null;
        CptCode.CptCodeEnum e = entity.getCode();
        return CptCodeDto.builder()
                .id(entity.getId())
                .code(e.name())
                .shortDescription(e.getShortDescription())
                .timeBased(e.isTimeBased())
                .units(e.getUnits())
                .category(entity.getCategory())
                .cost(entity.getCost())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public CptCode toEntity(CptCodeDto dto) {
        if (dto == null) return null;
        return CptCode.builder()
                .id(dto.getId())
                .code(CptCode.CptCodeEnum.valueOf(dto.getCode()))
                .category(dto.getCategory())
                .cost(dto.getCost())
                .build();
    }
}

