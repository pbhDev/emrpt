package com.patls.emrptbackend.mappers;

import com.patls.emrptbackend.dto.DocumentDto;
import com.patls.emrptbackend.entities.Document;
import com.patls.emrptbackend.entities.Employee;
import org.springframework.stereotype.Component;

@Component
public class DocumentMapper {

    public DocumentDto toDto(Document doc) {
        if (doc == null) return null;
        return DocumentDto.builder()
                .id(doc.getId())
                .patientId(doc.getPatientId())
                .uploadedById(doc.getUploadedBy() != null ? doc.getUploadedBy().getId() : null)
                .appointmentId(doc.getAppointmentId())
                .caseId(doc.getCaseId())
                .fileName(doc.getFileName())
                .fileType(doc.getFileType())
                .filePath(doc.getFilePath())
                .documentType(doc.getDocumentType())
                .description(doc.getDescription())
                .uploadedAt(doc.getUploadedAt())
                .createdAt(doc.getCreatedAt())
                .updatedAt(doc.getUpdatedAt())
                .build();
    }

    public Document toEntity(DocumentDto dto) {
        if (dto == null) return null;
        return Document.builder()
                .id(dto.getId())
                .patientId(dto.getPatientId())
                .uploadedBy(dto.getUploadedById() != null ? Employee.builder().id(dto.getUploadedById()).build() : null)
                .appointmentId(dto.getAppointmentId())
                .caseId(dto.getCaseId())
                .fileName(dto.getFileName())
                .fileType(dto.getFileType())
                .filePath(dto.getFilePath())
                .documentType(dto.getDocumentType())
                .description(dto.getDescription())
                .uploadedAt(dto.getUploadedAt())
                .build();
    }
}

