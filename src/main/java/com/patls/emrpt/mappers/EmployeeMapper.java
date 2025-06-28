package com.patls.emrpt.mappers;



import com.patls.emrpt.dto.EmployeeDto;
import com.patls.emrpt.dto.RoleDto;
import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.entities.Role;
import com.patls.emrpt.entities.Role.RoleName;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class EmployeeMapper {

    public EmployeeDto toDto(Employee employee) {
        if (employee == null) return null;

        return EmployeeDto.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .middleName(employee.getMiddleName())
                .username(employee.getUsername())
                // password not included when returning DTO
                .lastLogin(employee.getLastLogin())
                .loginAttempts(employee.getLoginAttempts())
                .dateOfBirth(employee.getDateOfBirth())
                .email(employee.getEmail())
                .phone(employee.getPhone())
                .gender(employee.getGender() != null ? employee.getGender().name() : null)
                .roleName(employee.getRole() != null ? employee.getRole().getName().name() : null)
                .isActive(employee.getIsActive())
                .createdAt(employee.getCreatedAt())
                .updatedAt(employee.getUpdatedAt())
                .build();
    }

    public Employee toEntity(EmployeeDto dto) {
        if (dto == null) return null;

        Employee employee = Employee.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .middleName(dto.getMiddleName())
                .username(dto.getUsername())
                // passwordHash must be set in service via encoder
                .lastLogin(dto.getLastLogin())
                .loginAttempts(dto.getLoginAttempts())
                .dateOfBirth(dto.getDateOfBirth())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .isActive(dto.getIsActive())
                .build();

        if (dto.getGender() != null) {
            employee.setGender(Employee.Gender.valueOf(dto.getGender()));
        }
        if (dto.getRoleName() != null) {

            Role newRole = new Role();
            //get value of RoleName from the ENUM
            RoleName roleName = RoleName.valueOf(dto.getRoleName());
            newRole.setName(roleName);
            employee.setRole(newRole);

        }
        return employee;
    }
    public Employee updateEntity(EmployeeDto dto, Employee employee) {
        if (dto == null) return null;

        if (!Objects.equals(dto.getFirstName(), employee.getFirstName())) {
            employee.setFirstName(dto.getFirstName());
        }
        if (!Objects.equals(dto.getLastName(), employee.getLastName())) {
            employee.setLastName(dto.getLastName());
        }
        if (!Objects.equals(dto.getMiddleName(), employee.getMiddleName())) {
            employee.setMiddleName(dto.getMiddleName());
        }
        if (!Objects.equals(dto.getUsername(), employee.getUsername())) {
            employee.setUsername(dto.getUsername());
        }
        // passwordHash must be set in service via encoder, so not here

        if (!Objects.equals(dto.getLastLogin(), employee.getLastLogin())) {
            employee.setLastLogin(dto.getLastLogin());
        }
        if (!Objects.equals(dto.getLoginAttempts(), employee.getLoginAttempts())) {
            employee.setLoginAttempts(dto.getLoginAttempts());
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
        if (dto.getGender() != null && employee.getGender() != Employee.Gender.valueOf(dto.getGender())) {
            employee.setGender(Employee.Gender.valueOf(dto.getGender()));
        }
        if (dto.getRoleName() != null) {
            RoleName newRoleName = RoleName.valueOf(dto.getRoleName());
            if (employee.getRole() == null || employee.getRole().getName() != newRoleName) {
                Role newRole = new Role();
                newRole.setName(newRoleName);
                employee.setRole(newRole);
            }
        }

        return employee;
    }

//    public Employee updateEntity(EmployeeDto dto, Employee employee) {
//        if (dto == null) return null;
//
//
//        employee.setFirstName(dto.getFirstName());
//        employee.setLastName(dto.getLastName());
//        employee.setMiddleName(dto.getMiddleName());
//        employee.setUsername(dto.getUsername());
//                // passwordHash must be set in service via encoder
//        employee.setLastLogin(dto.getLastLogin());
//        employee.setLoginAttempts(dto.getLoginAttempts());
//        employee.setDateOfBirth(dto.getDateOfBirth());
//        employee.setEmail(dto.getEmail());
//        employee.setPhone(dto.getPhone());
//        employee.setIsActive(dto.getIsActive());
//
//        if (dto.getGender() != null) {
//            employee.setGender(Employee.Gender.valueOf(dto.getGender()));
//        }
//        if (dto.getRoleName() != null) {
//
//            Role newRole = new Role();
//            //get value of RoleName from the ENUM
//            RoleName roleName = RoleName.valueOf(dto.getRoleName());
//            newRole.setName(roleName);
//            employee.setRole(newRole);
//
//        }
//        return employee;
//    }
}

