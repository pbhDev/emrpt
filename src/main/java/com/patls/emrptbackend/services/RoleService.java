package com.patls.emrptbackend.services;

import com.patls.emrptbackend.dto.RoleDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface RoleService {
    RoleDto createRole(RoleDto roleDto);
    RoleDto updateRole(UUID id, RoleDto roleDto);
    void deleteRole(UUID id);
    RoleDto getRoleById(UUID id);
    RoleDto getRoleByName(String name);
    Page<RoleDto> getAllRoles(Pageable pageable);
}
