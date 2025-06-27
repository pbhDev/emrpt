package com.patls.emrpt.mappers;

import com.patls.emrpt.dto.MessageRecipientDto;
import com.patls.emrpt.entities.MessageRecipient;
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
