package com.patls.emrptbackend.mappers;


import com.patls.emrptbackend.dto.RoleDto;
import com.patls.emrptbackend.entities.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {

    public RoleDto toDto(Role role) {
        if (role == null) return null;
        return RoleDto.builder()
                .id(role.getId())
                .name(role.getName().name())
                .description(role.getDescription())
                .createdAt(role.getCreatedAt())
                .updatedAt(role.getUpdatedAt())
                .build();
    }

    public Role toEntity(RoleDto dto) {
        if (dto == null) return null;
        Role role = Role.builder()
                .id(dto.getId())
                .name(Role.RoleName.valueOf(dto.getName()))
                .description(dto.getDescription())
                .build();
        return role;
    }
}

