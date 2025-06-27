package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.MessageDto;
import com.patls.emrpt.entities.Message.MessageStatus;
import com.patls.emrpt.services.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService service;

    @PostMapping
    public ResponseEntity<MessageDto> create(@RequestBody MessageDto dto) {
        return ResponseEntity.ok(service.createMessage(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MessageDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getMessageById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageDto> update(
            @PathVariable UUID id,
            @RequestBody MessageDto dto
    ) {
        return ResponseEntity.ok(service.updateMessage(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<MessageDto>> list(Pageable pageable) {
        return ResponseEntity.ok(service.getAllMessages(pageable));
    }

    @GetMapping("/sender/{senderId}")
    public ResponseEntity<Page<MessageDto>> bySender(
            @PathVariable UUID senderId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getBySender(senderId, pageable));
    }

    @GetMapping("/recipient/{recipientId}")
    public ResponseEntity<Page<MessageDto>> byRecipient(
            @PathVariable UUID recipientId, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByRecipient(recipientId, pageable));
    }

    @GetMapping("/unread")
    public ResponseEntity<Page<MessageDto>> unread(Pageable pageable) {
        return ResponseEntity.ok(service.getUnreadMessages(pageable));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<MessageDto>> byStatus(
            @PathVariable MessageStatus status, Pageable pageable
    ) {
        return ResponseEntity.ok(service.getByStatus(status, pageable));
    }

    @GetMapping("/drafts")
    public ResponseEntity<Page<MessageDto>> drafts(Pageable pageable) {
        return ResponseEntity.ok(service.getDrafts(pageable));
    }
}

