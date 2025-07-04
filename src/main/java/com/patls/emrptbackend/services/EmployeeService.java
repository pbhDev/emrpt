package com.patls.emrptbackend.services;

import com.patls.emrptbackend.dto.EmployeeDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto updateEmployee(UUID id, EmployeeDto employeeDto);
    void deleteEmployee(UUID id);
    EmployeeDto getEmployeeById(UUID id);
    Page<EmployeeDto> getAllEmployees(Pageable pageable);
    EmployeeDto getByUsername(String username);
}

