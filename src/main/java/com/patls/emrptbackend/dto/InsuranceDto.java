package com.patls.emrptbackend.dto;


import com.patls.emrptbackend.entities.Insurance.InsuranceType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsuranceDto {
    private UUID id;
    private String name;
    private String planName;
    private InsuranceType insuranceType;
    private String payerId;
    private boolean authorizationRequired;
    private String claimsEmail;
    private String phoneNumber;
    private String faxNumber;
    private String website;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private String notes;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

