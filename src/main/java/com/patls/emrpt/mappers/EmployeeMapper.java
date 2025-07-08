package com.patls.emrpt.mappers;

import com.patls.emrpt.dto.EmployeeDto;
import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.entities.Role;
import com.patls.emrpt.entities.Role.RoleName;
import com.patls.emrpt.repositories.RoleRepository;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class EmployeeMapper {
    private final RoleRepository roleRepository;

    public EmployeeMapper(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public EmployeeDto toDto(Employee employee) {
        if (employee == null) return null;

        return EmployeeDto.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .middleName(employee.getMiddleName())
                .lastName(employee.getLastName())
                .username(employee.getUsername())
                .dateOfBirth(employee.getDateOfBirth())
                .gender(employee.getGender() != null ? employee.getGender().name() : null)
                .email(employee.getEmail())
                .phone(employee.getPhone())
                .roleName(employee.getRole() != null ? employee.getRole().getName().name() : null)
                .isActive(employee.getIsActive())
                .createdAt(employee.getCreatedAt())
                .updatedAt(employee.getUpdatedAt())
                .build();
    }

    public Employee toEntity(EmployeeDto dto) {
        if (dto == null) return null;

        Employee employee = Employee.builder()
                // id will be null on creation; JPA will generate it
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .middleName(dto.getMiddleName())
                .lastName(dto.getLastName())
                .username(dto.getUsername())
                // passwordHash must be set in service via encoder
                .dateOfBirth(dto.getDateOfBirth())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .isActive(dto.getIsActive())
                .build();

        if (dto.getGender() != null) {
            employee.setGender(Employee.Gender.valueOf(dto.getGender()));
        }

        if (dto.getRoleName() != null) {
            RoleName rn = RoleName.valueOf(dto.getRoleName());
            Role role = roleRepository.findByName(rn)
                    .orElseThrow(() -> new IllegalArgumentException("Role not found: " + rn));
            employee.setRole(role);
        }

        return employee;
    }

    public Employee updateEntity(EmployeeDto dto, Employee employee) {
        if (dto == null) return employee;

        if (!Objects.equals(dto.getFirstName(), employee.getFirstName())) {
            employee.setFirstName(dto.getFirstName());
        }
        if (!Objects.equals(dto.getMiddleName(), employee.getMiddleName())) {
            employee.setMiddleName(dto.getMiddleName());
        }
        if (!Objects.equals(dto.getLastName(), employee.getLastName())) {
            employee.setLastName(dto.getLastName());
        }
        if (!Objects.equals(dto.getUsername(), employee.getUsername())) {
            employee.setUsername(dto.getUsername());
        }
        if (!Objects.equals(dto.getDateOfBirth(), employee.getDateOfBirth())) {
            employee.setDateOfBirth(dto.getDateOfBirth());
        }
        if (!Objects.equals(dto.getEmail(), employee.getEmail())) {
            employee.setEmail(dto.getEmail());
        }
        if (!Objects.equals(dto.getPhone(), employee.getPhone())) {
            employee.setPhone(dto.getPhone());
        }
        if (!Objects.equals(dto.getIsActive(), employee.getIsActive())) {
            employee.setIsActive(dto.getIsActive());
        }
        if (dto.getGender() != null) {
            Employee.Gender newGender = Employee.Gender.valueOf(dto.getGender());
            if (employee.getGender() != newGender) {
                employee.setGender(newGender);
            }
        }
        if (dto.getRoleName() != null) {
            RoleName newRoleName = RoleName.valueOf(dto.getRoleName());
            if (employee.getRole() == null || employee.getRole().getName() != newRoleName) {
                Role role = roleRepository.findByName(newRoleName)
                        .orElseThrow(() -> new IllegalArgumentException("Role not found: " + newRoleName));
                employee.setRole(role);
            }
        }

        return employee;
    }
}
