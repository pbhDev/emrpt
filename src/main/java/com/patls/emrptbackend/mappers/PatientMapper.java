package com.patls.emrptbackend.mappers;

import com.patls.emrptbackend.dto.PatientDto;
import com.patls.emrptbackend.entities.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {

    public PatientDto toDto(Patient patient) {
        if (patient == null) return null;
        return PatientDto.builder()
                .id(patient.getId())
                .firstName(patient.getFirstName())
                .middleName(patient.getMiddleName())
                .lastName(patient.getLastName())
                .dateOfBirth(patient.getDateOfBirth())
                .gender(patient.getGender())
                .email(patient.getEmail())
                .phoneNumber(patient.getPhoneNumber())
                .insuranceId(patient.getInsuranceId())
                .emergencyContactName(patient.getEmergencyContactName())
                .emergencyContactPhone(patient.getEmergencyContactPhone())
                .addressLine1(patient.getAddressLine1())
                .addressLine2(patient.getAddressLine2())
                .city(patient.getCity())
                .state(patient.getState())
                .zipCode(patient.getZipCode())
                .country(patient.getCountry())
                .profilePhotoUrl(patient.getProfilePhotoUrl())
                .notes(patient.getNotes())
                .preferredLanguage(patient.getPreferredLanguage())
                .consentSigned(patient.isConsentSigned())
                .status(patient.getStatus())
                .createdAt(patient.getCreatedAt())
                .updatedAt(patient.getUpdatedAt())
                .build();
    }

    public Patient toEntity(PatientDto dto) {
        if (dto == null) return null;
        Patient patient = Patient.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .middleName(dto.getMiddleName())
                .lastName(dto.getLastName())
                .dateOfBirth(dto.getDateOfBirth())
                .gender(dto.getGender())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .insuranceId(dto.getInsuranceId())
                .emergencyContactName(dto.getEmergencyContactName())
                .emergencyContactPhone(dto.getEmergencyContactPhone())
                .addressLine1(dto.getAddressLine1())
                .addressLine2(dto.getAddressLine2())
                .city(dto.getCity())
                .state(dto.getState())
                .zipCode(dto.getZipCode())
                .country(dto.getCountry())
                .profilePhotoUrl(dto.getProfilePhotoUrl())
                .notes(dto.getNotes())
                .preferredLanguage(dto.getPreferredLanguage())
                .consentSigned(dto.isConsentSigned())
                .status(dto.getStatus())
                .build();
        return patient;
    }
}
