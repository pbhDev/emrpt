package com.patls.emrptbackend.services;



import com.patls.emrptbackend.dto.MessageDto;
import com.patls.emrptbackend.entities.Message.MessageStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface MessageService {
    MessageDto createMessage(MessageDto dto);
    MessageDto updateMessage(UUID id, MessageDto dto);
    void deleteMessage(UUID id);
    MessageDto getMessageById(UUID id);
    Page<MessageDto> getAllMessages(Pageable pageable);
    Page<MessageDto> getBySender(UUID senderId, Pageable pageable);
    Page<MessageDto> getByRecipient(UUID recipientId, Pageable pageable);
    Page<MessageDto> getUnreadMessages(Pageable pageable);
    Page<MessageDto> getByStatus(MessageStatus status, Pageable pageable);
    Page<MessageDto> getDrafts(Pageable pageable);
}

