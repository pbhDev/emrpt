package com.patls.emrptbackend.mappers;


import com.patls.emrptbackend.dto.ContactDto;
import com.patls.emrptbackend.entities.Contact;
import org.springframework.stereotype.Component;

@Component
public class ContactMapper {

    public ContactDto toDto(Contact contact) {
        if (contact == null) return null;
        return ContactDto.builder()
                .id(contact.getId())
                .firstName(contact.getFirstName())
                .middleName(contact.getMiddleName())
                .lastName(contact.getLastName())
                .fullName(contact.getFullName())
                .contactType(contact.getContactType())
                .organizationName(contact.getOrganizationName())
                .jobTitle(contact.getJobTitle())
                .email(contact.getEmail())
                .phoneNumber(contact.getPhoneNumber())
                .alternatePhone(contact.getAlternatePhone())
                .faxNumber(contact.getFaxNumber())
                .addressLine1(contact.getAddressLine1())
                .addressLine2(contact.getAddressLine2())
                .city(contact.getCity())
                .state(contact.getState())
                .zipCode(contact.getZipCode())
                .country(contact.getCountry())
                .notes(contact.getNotes())
                .isActive(contact.isActive())
                .npiNumber(contact.getNpiNumber())
                .referralSource(contact.isReferralSource())
                .relationshipToPatient(contact.getRelationshipToPatient())
                .createdAt(contact.getCreatedAt())
                .updatedAt(contact.getUpdatedAt())
                .build();
    }

    public Contact toEntity(ContactDto dto) {
        if (dto == null) return null;
        return Contact.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .middleName(dto.getMiddleName())
                .lastName(dto.getLastName())
                .fullName(dto.getFullName())
                .contactType(dto.getContactType())
                .organizationName(dto.getOrganizationName())
                .jobTitle(dto.getJobTitle())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .alternatePhone(dto.getAlternatePhone())
                .faxNumber(dto.getFaxNumber())
                .addressLine1(dto.getAddressLine1())
                .addressLine2(dto.getAddressLine2())
                .city(dto.getCity())
                .state(dto.getState())
                .zipCode(dto.getZipCode())
                .country(dto.getCountry())
                .notes(dto.getNotes())
                .isActive(dto.isActive())
                .npiNumber(dto.getNpiNumber())
                .referralSource(dto.isReferralSource())
                .relationshipToPatient(dto.getRelationshipToPatient())
                .build();
    }
}

