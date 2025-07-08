package com.patls.emrpt.services;


import com.patls.emrpt.dto.ContactDto;
import com.patls.emrpt.entities.Contact.ContactType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ContactService {
    ContactDto createContact(ContactDto contactDto);
    ContactDto updateContact(UUID id, ContactDto contactDto);
    void deleteContact(UUID id);
    ContactDto getContactById(UUID id);
    Page<ContactDto> getAllContacts(Pageable pageable);
    Page<ContactDto> getContactsByType(ContactType type, Pageable pageable);
    Page<ContactDto> getActiveContacts(Pageable pageable);
}

