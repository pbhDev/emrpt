package com.patls.emrptbackend.dto;


import com.patls.emrptbackend.entities.MessageRecipient.RecipientType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageRecipientDto {
    private UUID id;
    private UUID messageId;
    private UUID recipientId;
    private RecipientType recipientType;
    private LocalDateTime readAt;
}

