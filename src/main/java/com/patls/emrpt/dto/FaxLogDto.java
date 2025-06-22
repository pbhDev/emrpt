package com.patls.emrpt.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FaxLogDto {
    private UUID id;
    private String direction;
    private String status;
    private String faxNumber;
    private String recipientName;
    private String senderName;
    private String subject;
    private UUID documentId;
    private UUID caseId;
    private UUID sentById;
    private Integer pages;
    private LocalDateTime sentAt;
    private LocalDateTime receivedAt;
    private String deliveryReport;
    private Integer retries;
    private String notes;
    private String directionType;
    private String externalReference;
    private boolean isConfidential;
    private List<UUID> attachmentIds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
