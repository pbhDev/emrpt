package com.patls.emrptbackend.controllers;

import com.patls.emrptbackend.dto.MessageDto;
import com.patls.emrptbackend.entities.Message.MessageStatus;
import com.patls.emrptbackend.services.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService service;

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<MessageDto> create(@RequestBody MessageDto dto) {
        return ResponseEntity.ok(service.createMessage(dto));
    }

    @GetMapping("/{id}")
    @PreAuthorize(
            "hasAnyRole('ADMIN','MANAGER') or " +
                    "@messageService.getMessageById(#id).senderId == authentication.principal.id or " +
                    "@messageService.getMessageById(#id).recipientId == authentication.principal.id"
    )
    public ResponseEntity<MessageDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getMessageById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize(
            "hasAnyRole('ADMIN','MANAGER') or " +
                    "@messageService.getMessageById(#id).senderId == authentication.principal.id"
    )
    public ResponseEntity<MessageDto> update(
            @PathVariable UUID id,
            @RequestBody MessageDto dto
    ) {
        return ResponseEntity.ok(service.updateMessage(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<MessageDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllMessages(pageable));
    }

    @GetMapping("/sender/{senderId}")
    @PreAuthorize(
            "hasAnyRole('ADMIN','MANAGER') or #senderId == authentication.principal.id"
    )
    public ResponseEntity<Page<MessageDto>> bySender(
            @PathVariable UUID senderId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getBySender(senderId, pageable));
    }

    @GetMapping("/recipient/{recipientId}")
    @PreAuthorize(
            "hasAnyRole('ADMIN','MANAGER') or #recipientId == authentication.principal.id"
    )
    public ResponseEntity<Page<MessageDto>> byRecipient(
            @PathVariable UUID recipientId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByRecipient(recipientId, pageable));
    }

    @GetMapping("/unread")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER') or isAuthenticated()")
    public ResponseEntity<Page<MessageDto>> unread(Pageable pageable) {
        return ResponseEntity.ok(service.getUnreadMessages(pageable));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<MessageDto>> byStatus(
            @PathVariable MessageStatus status, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByStatus(status, pageable));
    }

    @GetMapping("/drafts")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Page<MessageDto>> drafts(Pageable pageable) {
        return ResponseEntity.ok(service.getDrafts(pageable));
    }
}
