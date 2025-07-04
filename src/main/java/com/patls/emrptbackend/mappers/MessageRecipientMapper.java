package com.patls.emrptbackend.mappers;

import com.patls.emrptbackend.dto.MessageRecipientDto;
import com.patls.emrptbackend.entities.MessageRecipient;
import org.springframework.stereotype.Component;

@Component
public class MessageRecipientMapper {

    public MessageRecipientDto toDto(MessageRecipient mr) {
        if (mr == null) return null;
        return MessageRecipientDto.builder()
                .id(mr.getId())
                .messageId(mr.getMessageId())
                .recipientId(mr.getRecipientId())
                .recipientType(mr.getRecipientType())
                .readAt(mr.getReadAt())
                .build();
    }

    public MessageRecipient toEntity(MessageRecipientDto dto) {
        if (dto == null) return null;
        return MessageRecipient.builder()
                .id(dto.getId())
                .messageId(dto.getMessageId())
                .recipientId(dto.getRecipientId())
                .recipientType(dto.getRecipientType())
                .readAt(dto.getReadAt())
                .build();
    }
}
