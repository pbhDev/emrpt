package com.patls.emrpt.repositories;

import com.patls.emrpt.entities.Message;
import com.patls.emrpt.entities.Message.MessageStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MessageRepository extends JpaRepository<Message, UUID> {
    Page<Message> findBySenderId(UUID senderId, Pageable pageable);
    Page<Message> findByRecipientId(UUID recipientId, Pageable pageable);
    Page<Message> findByIsReadFalse(Pageable pageable);
    Page<Message> findByStatus(MessageStatus status, Pageable pageable);
    Page<Message> findByIsDraftTrue(Pageable pageable);
}

