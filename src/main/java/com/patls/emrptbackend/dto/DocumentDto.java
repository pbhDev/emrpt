package com.patls.emrptbackend.dto;


import com.patls.emrptbackend.entities.Document.DocumentType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentDto {
    private UUID id;
    private UUID patientId;
    private UUID uploadedById;
    private UUID appointmentId;
    private UUID caseId;
    private String fileName;
    private String fileType;
    private String filePath;
    private DocumentType documentType;
    private String description;
    private LocalDateTime uploadedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
