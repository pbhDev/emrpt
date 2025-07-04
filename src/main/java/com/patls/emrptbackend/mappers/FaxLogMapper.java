package com.patls.emrptbackend.mappers;

import com.patls.emrptbackend.dto.FaxLogDto;
import com.patls.emrptbackend.entities.FaxLog;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class FaxLogMapper {

    public FaxLogDto toDto(FaxLog faxLog) {
        return FaxLogDto.builder()
                .id(faxLog.getId())
                .direction(faxLog.getDirection().name())
                .status(faxLog.getStatus().name())
                .faxNumber(faxLog.getFaxNumber())
                .recipientName(faxLog.getRecipientName())
                .senderName(faxLog.getSenderName())
                .subject(faxLog.getSubject())
                .documentId(faxLog.getDocument() != null ? faxLog.getDocument().getId() : null)
                .caseId(faxLog.getCaseReference() != null ? faxLog.getCaseReference().getId() : null)
                .sentById(faxLog.getSentBy() != null ? faxLog.getSentBy().getId() : null)
                .pages(faxLog.getPages())
                .sentAt(faxLog.getSentAt())
                .receivedAt(faxLog.getReceivedAt())
                .deliveryReport(faxLog.getDeliveryReport())
                .retries(faxLog.getRetries())
                .notes(faxLog.getNotes())
                .directionType(faxLog.getDirectionType().name())
                .externalReference(faxLog.getExternalReference())
                .isConfidential(faxLog.isConfidential())
                .attachmentIds(faxLog.getAttachmentIds())
                .createdAt(faxLog.getCreatedAt())
                .updatedAt(faxLog.getUpdatedAt())
                .build();
    }

    public FaxLog toEntity(FaxLogDto dto) {
        FaxLog faxLog = FaxLog.builder()
                .id(dto.getId())
                .direction(FaxLog.Direction.valueOf(dto.getDirection()))
                .status(FaxLog.FaxStatus.valueOf(dto.getStatus()))
                .faxNumber(dto.getFaxNumber())
                .recipientName(dto.getRecipientName())
                .senderName(dto.getSenderName())
                .subject(dto.getSubject())
                .pages(dto.getPages())
                .sentAt(dto.getSentAt())
                .receivedAt(dto.getReceivedAt())
                .deliveryReport(dto.getDeliveryReport())
                .retries(dto.getRetries())
                .notes(dto.getNotes())
                .directionType(FaxLog.DirectionType.valueOf(dto.getDirectionType()))
                .externalReference(dto.getExternalReference())
                .isConfidential(dto.isConfidential())
                .attachmentIds(dto.getAttachmentIds())
                .build();

        // Note: related entities must be set separately if needed,
        // e.g., faxLog.setDocument(new Document(dto.getDocumentId()));
        //       faxLog.setCaseReference(new Case(dto.getCaseId()));
        //       faxLog.setSentBy(new Employee(dto.getSentById()));

        return faxLog;
    }

    public List<FaxLogDto> toDtoList(List<FaxLog> faxLogs) {
        return faxLogs.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
