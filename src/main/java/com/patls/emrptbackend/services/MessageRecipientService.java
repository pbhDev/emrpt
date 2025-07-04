package com.patls.emrptbackend.services;

import com.patls.emrptbackend.dto.MessageRecipientDto;
import com.patls.emrptbackend.entities.MessageRecipient.RecipientType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface MessageRecipientService {
    MessageRecipientDto createRecipient(MessageRecipientDto dto);
    MessageRecipientDto updateRecipient(UUID id, MessageRecipientDto dto);
    void deleteRecipient(UUID id);
    MessageRecipientDto getRecipientById(UUID id);
    Page<MessageRecipientDto> getAllRecipients(Pageable pageable);
    Page<MessageRecipientDto> getByMessage(UUID messageId, Pageable pageable);
    Page<MessageRecipientDto> getByRecipient(UUID recipientId, Pageable pageable);
    Page<MessageRecipientDto> getByType(RecipientType type, Pageable pageable);
    Page<MessageRecipientDto> getUnreadRecipients(Pageable pageable);
}

