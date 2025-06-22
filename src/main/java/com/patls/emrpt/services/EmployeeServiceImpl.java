package com.patls.emrpt.services;

// File: src/main/java/com/example/emr/services/impl/EmployeeServiceImpl.java


import com.patls.emrpt.dto.EmployeeDto;
import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.mappers.EmployeeMapper;
import com.patls.emrpt.repositories.EmployeeRepository;
import com.patls.emrpt.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public EmployeeDto createEmployee(EmployeeDto dto) {
        Employee emp = employeeMapper.toEntity(dto);
        // hash password before saving
        emp.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        Employee saved = employeeRepository.save(emp);
        return employeeMapper.toDto(saved);
    }

    @Override
    public EmployeeDto updateEmployee(UUID id, EmployeeDto dto) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + id));
        Employee toUpdate = employeeMapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        // if password provided, update hash
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            toUpdate.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        } else {
            toUpdate.setPasswordHash(existing.getPasswordHash());
        }
        Employee updated = employeeRepository.save(toUpdate);
        return employeeMapper.toDto(updated);
    }

    @Override
    public void deleteEmployee(UUID id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public EmployeeDto getEmployeeById(UUID id) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + id));
        return employeeMapper.toDto(emp);
    }

    @Override
    public Page<EmployeeDto> getAllEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable)
                .map(employeeMapper::toDto);
    }

    @Override
    public EmployeeDto getByUsername(String username) {
        Employee emp = employeeRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + username));
        return employeeMapper.toDto(emp);
    }
}

