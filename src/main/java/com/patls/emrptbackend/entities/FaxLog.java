package com.patls.emrptbackend.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "fax_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FaxLog {

    @Id
    @GeneratedValue
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(length = 10, nullable = false)
    private Direction direction;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private FaxStatus status;

    @Column(name = "fax_number", length = 20, nullable = false)
    private String faxNumber;

    @Column(name = "recipient_name", length = 100)
    private String recipientName;

    @Column(name = "sender_name", length = 100)
    private String senderName;

    @Column(length = 255)
    private String subject;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "document_id", foreignKey = @ForeignKey(name = "fk_fax_document"))
    private Document document;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "case_id", foreignKey = @ForeignKey(name = "fk_fax_case"))
    private Case caseReference;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "sent_by_id", foreignKey = @ForeignKey(name = "fk_fax_sent_by"))
    private Employee sentBy;

    @Column
    private Integer pages;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    @Column(name = "received_at")
    private LocalDateTime receivedAt;

    @Column(name = "delivery_report", columnDefinition = "TEXT")
    private String deliveryReport;

    @Column
    private Integer retries;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Enumerated(EnumType.STRING)
    @Column(name = "direction_type", length = 50)
    private DirectionType directionType;

    @Column(name = "external_reference", length = 100)
    private String externalReference;

    @Column(name = "is_confidential", nullable = false)
    private boolean isConfidential = false;

    @ElementCollection
    @CollectionTable(name = "fax_attachments", joinColumns = @JoinColumn(name = "fax_log_id"))
    @Column(name = "attachment_id")
    private List<UUID> attachmentIds;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum Direction {
        SENT,
        RECEIVED
    }

    public enum FaxStatus {
        SUCCESS,
        FAILED,
        IN_PROGRESS,
        QUEUED
    }

    public enum DirectionType {
        PATIENT_REFERRAL,
        INSURANCE_CLAIM,
        MEDICAL_RECORDS,
        OTHER
    }
}

