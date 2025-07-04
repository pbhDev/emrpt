package com.patls.emrptbackend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "cases",
        indexes = {
                @Index(name = "idx_case_patient_id", columnList = "patient_id"),
                @Index(name = "idx_case_status", columnList = "status"),
                @Index(name = "idx_case_case_type", columnList = "case_type"),
                @Index(name = "idx_case_diagnosis_code", columnList = "diagnosis_code")
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Case {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "patient_id", nullable = false)
    private UUID patientId;

    @Column(name = "primary_practitioner_id", nullable = false)
    private UUID primaryPractitionerId;

    @Column(name = "supervising_practitioner_id")
    private UUID supervisingPractitionerId;

    @Column(name = "clinic_id")
    private UUID clinicId;

    @Column(length = 100, nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "diagnosis_code", length = 20)
    private String diagnosisCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "case_type", length = 50)
    private CaseType caseType;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Status status;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "referring_provider", length = 100)
    private String referringProvider;

    @Column(columnDefinition = "TEXT")
    private String goals;

    @Column(name = "treatment_plan", columnDefinition = "TEXT")
    private String treatmentPlan;

    @Column(name = "outcome_summary", columnDefinition = "TEXT")
    private String outcomeSummary;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum CaseType {
        ACUTE,
        CHRONIC,
        POST_OP,
        MAINTENANCE,
        OTHER
    }

    public enum Priority {
        HIGH,
        MEDIUM,
        LOW
    }

    public enum Status {
        OPEN,
        ON_HOLD,
        CLOSED
    }
}
