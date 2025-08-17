package com.patls.emrpt.mappers;

import com.patls.emrpt.dto.PatientDto;
import com.patls.emrpt.entities.Contact;
import com.patls.emrpt.entities.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {

    /**
     * Convert a Patient entity to a PatientDto.
     */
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
                // physician info
                .physicianJobTitle(patient.getPrimaryCarePhysician() != null
                        ? patient.getPrimaryCarePhysician().getJobTitle()
                        : null)
                .physicianFirstName(patient.getPrimaryCarePhysician() != null
                        ? patient.getPrimaryCarePhysician().getFirstName()
                        : null)
                .physicianLastName(patient.getPrimaryCarePhysician() != null
                        ? patient.getPrimaryCarePhysician().getLastName()
                        : null)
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

    /**
     * Convert a PatientDto to a new Patient entity.
     * Note: This does NOT set id, createdAt, updatedAt.
     */
    public Patient toEntity(PatientDto dto) {
        if (dto == null) return null;

        Patient patient = Patient.builder()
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

        // Note: We do not set the physician here because we need to
        // look up or create the Contact first (handled in your service)

        return patient;
    }

    /**
     * Update an existing Patient entity with values from the DTO.
     * Does NOT handle primaryCarePhysician—service must do that.
     */
    public void updateEntity(PatientDto dto, Patient patient) {
        if (dto == null || patient == null) return;

        patient.setFirstName(dto.getFirstName());
        patient.setMiddleName(dto.getMiddleName());
        patient.setLastName(dto.getLastName());
        patient.setDateOfBirth(dto.getDateOfBirth());
        patient.setGender(dto.getGender());
        patient.setEmail(dto.getEmail());
        patient.setPhoneNumber(dto.getPhoneNumber());
        patient.setInsuranceId(dto.getInsuranceId());
        // physician handled separately
        patient.setEmergencyContactName(dto.getEmergencyContactName());
        patient.setEmergencyContactPhone(dto.getEmergencyContactPhone());
        patient.setAddressLine1(dto.getAddressLine1());
        patient.setAddressLine2(dto.getAddressLine2());
        patient.setCity(dto.getCity());
        patient.setState(dto.getState());
        patient.setZipCode(dto.getZipCode());
        patient.setCountry(dto.getCountry());
        patient.setProfilePhotoUrl(dto.getProfilePhotoUrl());
        patient.setNotes(dto.getNotes());
        patient.setPreferredLanguage(dto.getPreferredLanguage());
        patient.setConsentSigned(dto.isConsentSigned());
        patient.setStatus(dto.getStatus());
        // createdAt/updatedAt remain unchanged—they are managed by Hibernate
    }
}
