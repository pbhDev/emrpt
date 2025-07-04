package com.patls.emrptbackend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "treatments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Treatment {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "patient_id", nullable = false)
    private UUID patientId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(name = "appointment_id")
    private UUID appointmentId;

    @Column(name = "case_id")
    private UUID caseId;

    @Enumerated(EnumType.STRING)
    @Column(name = "treatment_type", length = 50, nullable = false)
    private TreatmentType treatmentType;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private Status status;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Column(name = "effectiveness_rating")
    private Integer effectivenessRating; // optional 1–10 scale

    @Column(name = "performed_at", nullable = false)
    private LocalDateTime performedAt;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum TreatmentType {
        MANUAL_THERAPY,
        THERAPEUTIC_EXERCISE,
        ULTRASOUND,
        ELECTRICAL_STIMULATION,
        HEAT,
        ICE,
        EDUCATION,
        TELEHEALTH_SESSION,
        OTHER
    }

    public enum Status {
        COMPLETED,
        SKIPPED,
        CANCELLED,
        RESCHEDULED
    }
}
