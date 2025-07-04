package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.MessageRecipientDto;
import com.patls.emrptbackend.entities.MessageRecipient.RecipientType;
import com.patls.emrptbackend.services.MessageRecipientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/message-recipients")
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
@RequiredArgsConstructor
public class MessageRecipientController {

    private final MessageRecipientService service;

    @PostMapping
    public ResponseEntity<MessageRecipientDto> create(@RequestBody MessageRecipientDto dto) {
        return ResponseEntity.ok(service.createRecipient(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MessageRecipientDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getRecipientById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageRecipientDto> update(
            @PathVariable UUID id,
            @RequestBody MessageRecipientDto dto
    ) {
        return ResponseEntity.ok(service.updateRecipient(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteRecipient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<MessageRecipientDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllRecipients(pageable));
    }

    @GetMapping("/message/{messageId}")
    public ResponseEntity<Page<MessageRecipientDto>> byMessage(
            @PathVariable UUID messageId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByMessage(messageId, pageable));
    }

    @GetMapping("/recipient/{recipientId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER') or #recipientId == authentication.principal.id")
    public ResponseEntity<Page<MessageRecipientDto>> byRecipient(
            @PathVariable UUID recipientId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByRecipient(recipientId, pageable));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<Page<MessageRecipientDto>> byType(
            @PathVariable RecipientType type, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByType(type, pageable));
    }

    @GetMapping("/unread")
    public ResponseEntity<Page<MessageRecipientDto>> unread(Pageable pageable) {
        return ResponseEntity.ok(service.getUnreadRecipients(pageable));
    }
}
