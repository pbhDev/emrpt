package com.patls.emrpt.services;


import com.patls.emrpt.dto.ContactDto;
import com.patls.emrpt.entities.Contact;
import com.patls.emrpt.entities.Contact.ContactType;
import com.patls.emrpt.mappers.ContactMapper;
import com.patls.emrpt.repositories.ContactRepository;
import com.patls.emrpt.services.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;
    private final ContactMapper contactMapper;

    @Override
    public ContactDto createContact(ContactDto dto) {
        Contact contact = contactMapper.toEntity(dto);
        Contact saved = contactRepository.save(contact);
        return contactMapper.toDto(saved);
    }

    @Override
    public ContactDto updateContact(UUID id, ContactDto dto) {
        Contact existing = contactRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contact not found: " + id));
        Contact toUpdate = contactMapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        Contact updated = contactRepository.save(toUpdate);
        return contactMapper.toDto(updated);
    }

    @Override
    public void deleteContact(UUID id) {
        contactRepository.deleteById(id);
    }

    @Override
    public ContactDto getContactById(UUID id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contact not found: " + id));
        return contactMapper.toDto(contact);
    }

    @Override
    public Page<ContactDto> getAllContacts(Pageable pageable) {
        return contactRepository.findAll(pageable)
                .map(contactMapper::toDto);
    }

    @Override
    public Page<ContactDto> getContactsByType(ContactType type, Pageable pageable) {
        return contactRepository.findByContactType(type, pageable)
                .map(contactMapper::toDto);
    }

    @Override
    public Page<ContactDto> getActiveContacts(Pageable pageable) {
        return contactRepository.findByIsActiveTrue(pageable)
                .map(contactMapper::toDto);
    }
}

