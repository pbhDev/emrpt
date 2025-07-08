package com.patls.emrpt.dto;

import lombok.*;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDto {
    private UUID id;
    private String firstName;
    private String lastName;
    private String middleName;
    private String username;
    private String password;       // raw password from client
    private LocalDateTime lastLogin;
    private Integer loginAttempts;
    private LocalDate dateOfBirth;
    private String email;
    private String phone;
    private String gender;
    private String roleName;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
