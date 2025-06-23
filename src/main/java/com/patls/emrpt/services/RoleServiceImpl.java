package com.patls.emrpt.services;

import com.patls.emrpt.dto.RoleDto;
import com.patls.emrpt.entities.Role;
import com.patls.emrpt.mappers.RoleMapper;
import com.patls.emrpt.repositories.RoleRepository;
import com.patls.emrpt.services.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    public RoleDto createRole(RoleDto roleDto) {
        Role role = roleMapper.toEntity(roleDto);
        Role saved = roleRepository.save(role);
        return roleMapper.toDto(saved);
    }

    @Override
    public RoleDto updateRole(UUID id, RoleDto roleDto) {
        Role existing = roleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Role not found: " + id));
        Role toUpdate = roleMapper.toEntity(roleDto);
        toUpdate.setId(existing.getId());
        Role updated = roleRepository.save(toUpdate);
        return roleMapper.toDto(updated);
    }

    @Override
    public void deleteRole(UUID id) {
        roleRepository.deleteById(id);
    }

    @Override
    public RoleDto getRoleById(UUID id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Role not found: " + id));
        return roleMapper.toDto(role);
    }

    @Override
    public RoleDto getRoleByName(String name) {
        Role role = roleRepository.findByName(Role.RoleName.valueOf(name))
                .orElseThrow(() -> new IllegalArgumentException("Role not found: " + name));
        return roleMapper.toDto(role);
    }

    @Override
    public Page<RoleDto> getAllRoles(Pageable pageable) {
        return roleRepository.findAll(pageable).map(roleMapper::toDto);
    }
}
