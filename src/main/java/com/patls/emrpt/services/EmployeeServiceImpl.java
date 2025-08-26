package com.patls.emrpt.services;

import com.patls.emrpt.dto.EmployeeDto;
import com.patls.emrpt.dto.PatientDto;
import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.entities.Patient;
import com.patls.emrpt.entities.Role;
import com.patls.emrpt.mappers.EmployeeMapper;
import com.patls.emrpt.repositories.EmployeeRepository;
import com.patls.emrpt.repositories.EmployeeSpecification;
import com.patls.emrpt.repositories.PatientSpecification;
import com.patls.emrpt.repositories.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final CacheManager cacheManager;
    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;
    private final EmployeeMapper employeeMapper;
    private final PasswordEncoder passwordEncoder;


    @Transactional
    @Override
    public EmployeeDto createEmployee(EmployeeDto dto) {
        Employee emp = employeeMapper.toEntity(dto);
        // reset login attempts
        emp.setLoginAttempts(0);
        // resolve role by name
        Role.RoleName rn = Role.RoleName.valueOf(dto.getRoleName());
        if (rn != null){
            //match the role from the Role table, assign it to employee
            Role role = roleRepository.findByName(rn)
                    .orElseThrow(() -> new IllegalArgumentException("Role not found: " + rn));
            emp.setRole(role);
        }

        // hash password before saving
        emp.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        Employee saved = employeeRepository.save(emp);
        employeeRepository.flush();
        cacheManager.getCache("users").evict(saved.getUsername());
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
            // full update; including switching roles
            Role.RoleName rn = Role.RoleName.valueOf(dto.getRoleName());
            System.out.println(" this is the Role = "+ rn);
            Role role = roleRepository.findByName(rn)
                    .orElseThrow(() -> new IllegalArgumentException("Role not found: " + rn));
            existing.setRole(role);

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
    public List<EmployeeDto> search(String name, String dob) {
        LocalDate dateOfBirth = null;

        // 1. Parse the date of birth string if it's provided and valid.
        if (dob != null && !dob.trim().isEmpty()) {
            try {
                dateOfBirth = LocalDate.parse(dob);
            } catch (DateTimeParseException e) {
                // It's good practice to log this for debugging, but we can safely
                // continue the search without the date filter.
                System.out.println("Invalid date format for dateOfBirth: " + dob);
            }
        }

        // 2. Create the specification with whatever criteria we have.
        // This will work even if name or dateOfBirth is null.
        Specification<Employee> spec = EmployeeSpecification.findByCriteria(name, String.valueOf(dateOfBirth));

        // 3. Execute the search with the specification.
        List<Employee> employees = employeeRepository.findAll(spec);
        System.out.println("==> Total employees found: " + employees.size());

        // 4. Map the results to DTOs.
        return employees.stream()
                .map(employeeMapper::toDto)
                .collect(Collectors.toList());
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

