package com.patls.emrptbackend.dto;

import com.patls.emrptbackend.entities.Contact.ContactType;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactDto {
    private UUID id;
    private String firstName;
    private String middleName;
    private String lastName;
    private String fullName;
    private ContactType contactType;
    private String organizationName;
    private String jobTitle;
    private String email;
    private String phoneNumber;
    private String alternatePhone;
    private String faxNumber;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private String notes;
    private boolean isActive;
    private String npiNumber;
    private boolean referralSource;
    private String relationshipToPatient;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

