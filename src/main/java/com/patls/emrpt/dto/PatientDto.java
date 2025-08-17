package com.patls.emrpt.dto;

import com.patls.emrpt.entities.Patient.Gender;
import com.patls.emrpt.entities.Patient.Status;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientDto {
    private UUID id;
    private String firstName;
    private String middleName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String email;
    private String phoneNumber;
    private UUID insuranceId;
    private String  physicianJobTitle;
    private String  physicianFirstName;
    private String  physicianLastName;
    private String emergencyContactName;
    private String emergencyContactPhone;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private String profilePhotoUrl;
    private String notes;
    private String preferredLanguage;
    private boolean consentSigned;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


}

