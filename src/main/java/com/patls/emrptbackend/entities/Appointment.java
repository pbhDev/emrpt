package com.patls.emrptbackend.entities;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Appointment {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(name = "patient_id", nullable = false)
    private UUID patientId; // This should link to your Patient entity (FK or join later)

    @Column(name = "case_id")
    private UUID caseId; // Optional link to a Case record

    @Enumerated(EnumType.STRING)
    @Column(name = "appointment_type", length = 50, nullable = false)
    private AppointmentType appointmentType;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private Status status;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @Column(length = 500)
    private String notes;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum AppointmentType {
        INITIAL_EVALUATION,
        FOLLOW_UP,
        TELEHEALTH,
        CONSULTATION,
        REEVALUATION
    }

    public enum Status {
        SCHEDULED,
        COMPLETED,
        CANCELLED,
        NO_SHOW,
        RESCHEDULED
    }
}

