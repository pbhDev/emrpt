package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.AuthRequest;
import com.patls.emrpt.dto.AuthResponse;
import com.patls.emrpt.dto.EmployeeDto;
import com.patls.emrpt.dto.PatientDto;
import com.patls.emrpt.security.JwtTokenProvider;
import com.patls.emrpt.services.EmployeeService;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    private final AuthenticationManager authManager;
    private final JwtTokenProvider jwtTokenProvider;

    // only ADMIN or MANAGER may create new employees
    //@PermitAll
    @PostMapping("/auth/dashboard/employees")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto dto) {
        System.out.println("Name received: "+ dto.getFirstName() + " " + dto.getLastName());
        return ResponseEntity.ok(employeeService.createEmployee(dto));
    }

    // an employee can fetch their own record, or ADMIN/MANAGER anyone's
    @GetMapping("/{id}")
    //@PermitAll
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER') or #id == authentication.principal.id")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable UUID id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    // update: ADMIN/MANAGER can do full update, but everyone can update their own phone/email/password
    @PutMapping("/{id}")
    @PermitAll
//    @PreAuthorize("hasAnyRole('ADMIN','MANAGER') or #id == authentication.principal.id")
    public ResponseEntity<EmployeeDto> updateEmployee(
            @PathVariable UUID id,
            @RequestBody EmployeeDto dto
    ) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, dto));
    }

    // only ADMIN or MANAGER may delete
    @DeleteMapping("/auth/dashboard/employees/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Void> deleteEmployee(@PathVariable UUID id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    // anyone except these roles 'OTHER', 'PATIENT'
    @GetMapping("/auth/dashboard/all-employees")
    @PreAuthorize("!hasAnyRole('OTHER','PATIENT')")
    public ResponseEntity<Page<EmployeeDto>> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size ,  // default size 5
            @RequestParam(defaultValue = "lastName,ASC") String sort
    ) {
        // sort param e.g. "last_name,asc"
        String[] parts = sort.split(",", 2);
        String property = parts[0].trim();
        Sort.Direction direction = parts.length > 1
                ? Sort.Direction.fromString(parts[1].toUpperCase().trim())
                : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, direction, property);
        return ResponseEntity.ok(employeeService.getAllEmployees(pageable));
    }

    @GetMapping("/auth/dashboard/search-by-name")
    public ResponseEntity<List<EmployeeDto>> search(
            // FIX: Combined firstName and lastName into a single 'name' parameter
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String dob
    ) {
        // FIX: Wildcard check now uses the 'name' parameter
        if ("*".equals(name)) {
            Page<EmployeeDto> allEmployeesPage = employeeService.getAllEmployees(Pageable.unpaged());
            return ResponseEntity.ok(allEmployeesPage.getContent());
        }

        // FIX: Pass the new 'name' parameter to the service
        List<EmployeeDto> matchingEmployees = employeeService.search(name, dob);
        return ResponseEntity.ok(matchingEmployees);
    }


//    @GetMapping("/auth/dashboard/all-employees")
//    @PreAuthorize("!hasAnyRole('OTHER','PATIENT')")
//    public ResponseEntity<Page<EmployeeDto>> getAllEmployees(Pageable pageable) {
//        return ResponseEntity.ok(employeeService.getAllEmployees(pageable));
//    }

    // ADMIN/MANAGER or the user themselves
    @GetMapping("/username/{username}")
    @PermitAll
//    @PreAuthorize("hasAnyRole('ADMIN','MANAGER') or #username == principal.username")
    public ResponseEntity<EmployeeDto> getByUsername(@PathVariable String username) {
        return ResponseEntity.ok(employeeService.getByUsername(username));
    }

}


//
//@RestController
//@RequestMapping("/api/employees")
//@RequiredArgsConstructor
//public class EmployeeController {
//
//    private final EmployeeService employeeService;
//
//    @PostMapping
//    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
//        EmployeeDto created = employeeService.createEmployee(employeeDto);
//        return ResponseEntity.ok(created);
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable UUID id) {
//        EmployeeDto dto = employeeService.getEmployeeById(id);
//        return ResponseEntity.ok(dto);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<EmployeeDto> updateEmployee(
//            @PathVariable UUID id,
//            @RequestBody EmployeeDto employeeDto
//    ) {
//        EmployeeDto updated = employeeService.updateEmployee(id, employeeDto);
//        return ResponseEntity.ok(updated);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteEmployee(@PathVariable UUID id) {
//        employeeService.deleteEmployee(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @GetMapping
//    public ResponseEntity<Page<EmployeeDto>> listAllEmployees(Pageable pageable) {
//        Page<EmployeeDto> page = employeeService.getAllEmployees(pageable);
//        return ResponseEntity.ok(page);
//    }
//
//    @GetMapping("/username/{username}")
//    public ResponseEntity<EmployeeDto> getByUsername(@PathVariable String username) {
//        EmployeeDto dto = employeeService.getByUsername(username);
//        return ResponseEntity.ok(dto);
//    }
//}
