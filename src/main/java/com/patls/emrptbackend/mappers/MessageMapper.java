package com.patls.emrptbackend.mappers;


import com.patls.emrptbackend.dto.MessageDto;
import com.patls.emrptbackend.entities.Message;
import org.springframework.stereotype.Component;

@Component
public class MessageMapper {

    public MessageDto toDto(Message m) {
        if (m == null) return null;
        return MessageDto.builder()
                .id(m.getId())
                .subject(m.getSubject())
                .body(m.getBody())
                .senderId(m.getSenderId())
                .senderType(m.getSenderType())
                .recipientId(m.getRecipientId())
                .recipientType(m.getRecipientType())
                .sentAt(m.getSentAt())
                .readAt(m.getReadAt())
                .isRead(m.isRead())
                .isArchived(m.isArchived())
                .isImportant(m.isImportant())
                .messageType(m.getMessageType())
                .deliveryMethod(m.getDeliveryMethod())
                .status(m.getStatus())
                .relatedCaseId(m.getRelatedCaseId())
                .parentId(m.getParentId())
                .attachmentIds(m.getAttachmentIds())
                .tags(m.getTags())
                .emailAddress(m.getEmailAddress())
                .isDraft(m.isDraft())
                .createdAt(m.getCreatedAt())
                .updatedAt(m.getUpdatedAt())
                .build();
    }

    public Message toEntity(MessageDto dto) {
        if (dto == null) return null;
        return Message.builder()
                .id(dto.getId())
                .subject(dto.getSubject())
                .body(dto.getBody())
                .senderId(dto.getSenderId())
                .senderType(dto.getSenderType())
                .recipientId(dto.getRecipientId())
                .recipientType(dto.getRecipientType())
                .sentAt(dto.getSentAt())
                .readAt(dto.getReadAt())
                .isRead(dto.isRead())
                .isArchived(dto.isArchived())
                .isImportant(dto.isImportant())
                .messageType(dto.getMessageType())
                .deliveryMethod(dto.getDeliveryMethod())
                .status(dto.getStatus())
                .relatedCaseId(dto.getRelatedCaseId())
                .parentId(dto.getParentId())
                .attachmentIds(dto.getAttachmentIds())
                .tags(dto.getTags())
                .emailAddress(dto.getEmailAddress())
                .isDraft(dto.isDraft())
                .build();
    }
}
