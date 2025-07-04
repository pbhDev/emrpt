package com.patls.emrptbackend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "documents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Document {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "patient_id", nullable = false)
    private UUID patientId;

    @ManyToOne
    @JoinColumn(name = "uploaded_by")
    private Employee uploadedBy;

    @Column(name = "appointment_id")
    private UUID appointmentId;

    @Column(name = "case_id")
    private UUID caseId;

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @Column(name = "file_type", length = 100)
    private String fileType; // e.g., application/pdf, image/png

    @Column(name = "file_path", nullable = false)
    private String filePath; // Path or storage location (e.g., local disk or S3 URL)

    @Enumerated(EnumType.STRING)
    @Column(name = "document_type", nullable = false, length = 50)
    private DocumentType documentType;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "uploaded_at")
    private LocalDateTime uploadedAt;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum DocumentType {
        INTAKE_FORM,
        IMAGING,
        REFERRAL,
        MEDICAL_HISTORY,
        LAB_REPORT,
        TREATMENT_PLAN,
        OTHER
    }
}
