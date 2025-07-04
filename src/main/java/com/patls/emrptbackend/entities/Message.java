package com.patls.emrptbackend.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "messages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Message {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(length = 255)
    private String subject;

    @Column(columnDefinition = "TEXT")
    private String body;

    @Column(name = "sender_id", nullable = false)
    private UUID senderId;

    @Enumerated(EnumType.STRING)
    @Column(name = "sender_type", length = 30, nullable = false)
    private PartyType senderType;

    @Column(name = "recipient_id", nullable = false)
    private UUID recipientId;

    @Enumerated(EnumType.STRING)
    @Column(name = "recipient_type", length = 30, nullable = false)
    private PartyType recipientType;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    @Column(name = "read_at")
    private LocalDateTime readAt;

    @Column(name = "is_read")
    private boolean isRead = false;

    @Column(name = "is_archived")
    private boolean isArchived = false;

    @Column(name = "is_important")
    private boolean isImportant = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "message_type", length = 30)
    private MessageType messageType;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_method", length = 30)
    private DeliveryMethod deliveryMethod;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private MessageStatus status;

    @Column(name = "related_case_id")
    private UUID relatedCaseId;

    @Column(name = "parent_id")
    private UUID parentId;

    @ElementCollection
    @CollectionTable(name = "message_attachments", joinColumns = @JoinColumn(name = "message_id"))
    @Column(name = "attachment_id")
    private List<UUID> attachmentIds;

    @ElementCollection
    @CollectionTable(name = "message_tags", joinColumns = @JoinColumn(name = "message_id"))
    @Column(name = "tag")
    private List<String> tags;

    @Column(name = "email_address", length = 255)
    private String emailAddress;

    @Column(name = "is_draft", nullable = false)
    private boolean isDraft = false;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // ENUMS

    public enum PartyType {
        EMPLOYEE,
        PATIENT,
        CONTACT,
        GROUP,
        OTHER
    }

    public enum MessageType {
        INTERNAL,
        EMAIL,
        SYSTEM_ALERT,
        NOTIFICATION
    }

    public enum DeliveryMethod {
        EMAIL,
        SMS,
        IN_APP
    }

    public enum MessageStatus {
        SENT,
        QUEUED,
        FAILED
    }
}

