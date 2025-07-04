package com.patls.emrptbackend.dto;

import com.patls.emrptbackend.entities.Message.DeliveryMethod;
import com.patls.emrptbackend.entities.Message.MessageStatus;
import com.patls.emrptbackend.entities.Message.MessageType;
import com.patls.emrptbackend.entities.Message.PartyType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageDto {
    private UUID id;
    private String subject;
    private String body;
    private UUID senderId;
    private PartyType senderType;
    private UUID recipientId;
    private PartyType recipientType;
    private LocalDateTime sentAt;
    private LocalDateTime readAt;
    private boolean isRead;
    private boolean isArchived;
    private boolean isImportant;
    private MessageType messageType;
    private DeliveryMethod deliveryMethod;
    private MessageStatus status;
    private UUID relatedCaseId;
    private UUID parentId;
    private List<UUID> attachmentIds;
    private List<String> tags;
    private String emailAddress;
    private boolean isDraft;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

