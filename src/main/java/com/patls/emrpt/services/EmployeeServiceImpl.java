package com.patls.emrpt.services;

import com.patls.emrpt.dto.EmployeeDto;
import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.mappers.EmployeeMapper;
import com.patls.emrpt.repositories.EmployeeRepository;
import com.patls.emrpt.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.GrantedAuthority;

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
    //returns true if the current user has the given role.
    private boolean hasRole(String role) {
        return SecurityContextHolder.getContext()
                .getAuthentication()
                .getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_" + role));
    }

    @Override
    public EmployeeDto updateEmployee(UUID id, EmployeeDto dto) {

        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + id));

        // if not ADMIN/MANAGER, ensure the user is only updating themselves
        UUID me = ((Employee) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal()).getId();
        if (!hasRole("ADMIN") && !hasRole("MANAGER") && !me.equals(id)) {
            throw new AccessDeniedException("Access Denied. You can only update your own profile");
        }

        if (!hasRole("ADMIN") && !hasRole("MANAGER")) {
            // a normal employee may only change phone, email, and password. Data come from the dto
            existing.setPhone(dto.getPhone());
            existing.setEmail(dto.getEmail());

            // if password provided, update hash
            if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
                existing.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
            } else {
                existing.setPasswordHash(existing.getPasswordHash());
            }

            Employee updated = employeeRepository.save(existing);
            return employeeMapper.toDto(updated);

        }
        //if it is an MANAGER or ADMIN , the whole dto is taken into account
        Employee toUpdate = employeeMapper.updateEntity(dto,existing);
        // if password provided, update hash
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            toUpdate.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        } else {
            toUpdate.setPasswordHash(existing.getPasswordHash());
        }
        toUpdate.setId(existing.getId());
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

