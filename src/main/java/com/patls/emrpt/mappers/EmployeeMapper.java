package com.patls.emrpt.mappers;



import com.patls.emrpt.dto.EmployeeDto;
import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.entities.Role;
import org.springframework.stereotype.Component;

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
            //employee.setRole(new Role(Role.RoleName.valueOf(dto.getRoleName())));
        }
        return employee;
    }
}

