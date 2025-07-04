package com.patls.emrptbackend.services;


import com.patls.emrptbackend.dto.DocumentDto;
import com.patls.emrptbackend.entities.Document.DocumentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface DocumentService {
    DocumentDto createDocument(DocumentDto documentDto);
    DocumentDto updateDocument(UUID id, DocumentDto documentDto);
    void deleteDocument(UUID id);
    DocumentDto getDocumentById(UUID id);
    Page<DocumentDto> getAllDocuments(Pageable pageable);
    Page<DocumentDto> getByPatient(UUID patientId, Pageable pageable);
    Page<DocumentDto> getByUploader(UUID employeeId, Pageable pageable);
    Page<DocumentDto> getByCase(UUID caseId, Pageable pageable);
    Page<DocumentDto> getByAppointment(UUID appointmentId, Pageable pageable);
    Page<DocumentDto> getByType(DocumentType type, Pageable pageable);
}

