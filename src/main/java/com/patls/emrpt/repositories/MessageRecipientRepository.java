package com.patls.emrpt.repositories;



import com.patls.emrpt.entities.MessageRecipient;
import com.patls.emrpt.entities.MessageRecipient.RecipientType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MessageRecipientRepository extends JpaRepository<MessageRecipient, UUID> {
    Page<MessageRecipient> findByMessageId(UUID messageId, Pageable pageable);
    Page<MessageRecipient> findByRecipientId(UUID recipientId, Pageable pageable);
    Page<MessageRecipient> findByRecipientType(RecipientType recipientType, Pageable pageable);
    Page<MessageRecipient> findByReadAtIsNull(Pageable pageable);  // unread messages
}
