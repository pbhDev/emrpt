package com.patls.emrptbackend.repositories;


import com.patls.emrptbackend.entities.Document;
import com.patls.emrptbackend.entities.Document.DocumentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DocumentRepository extends JpaRepository<Document, UUID> {
    Page<Document> findByPatientId(UUID patientId, Pageable pageable);
    Page<Document> findByUploadedBy_Id(UUID employeeId, Pageable pageable);
    Page<Document> findByCaseId(UUID caseId, Pageable pageable);
    Page<Document> findByAppointmentId(UUID appointmentId, Pageable pageable);
    Page<Document> findByDocumentType(DocumentType type, Pageable pageable);
}
