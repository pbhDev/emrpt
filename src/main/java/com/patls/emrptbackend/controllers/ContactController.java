package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.ContactDto;
import com.patls.emrptbackend.entities.Contact.ContactType;
import com.patls.emrptbackend.services.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    public ResponseEntity<ContactDto> createContact(@RequestBody ContactDto dto) {
        return ResponseEntity.ok(contactService.createContact(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactDto> getContactById(@PathVariable UUID id) {
        return ResponseEntity.ok(contactService.getContactById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactDto> updateContact(
            @PathVariable UUID id,
            @RequestBody ContactDto dto
    ) {
        return ResponseEntity.ok(contactService.updateContact(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable UUID id) {
        contactService.deleteContact(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<ContactDto>> listContacts(Pageable pageable) {
        return ResponseEntity.ok(contactService.getAllContacts(pageable));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<Page<ContactDto>> listByType(
            @PathVariable ContactType type,
            Pageable pageable
    ) {
        return ResponseEntity.ok(contactService.getContactsByType(type, pageable));
    }

    @GetMapping("/active")
    public ResponseEntity<Page<ContactDto>> listActive(Pageable pageable) {
        return ResponseEntity.ok(contactService.getActiveContacts(pageable));
    }
}

