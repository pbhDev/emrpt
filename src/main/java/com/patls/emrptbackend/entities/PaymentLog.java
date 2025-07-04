package com.patls.emrptbackend.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "payment_logs",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_payment_reference_amount",
                        columnNames = {"reference_number", "amount"}
                )
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentLog {

    @Id
    @GeneratedValue
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "payer_type", length = 20, nullable = false)
    private PayerType payerType;

    @Column(name = "payer_id", nullable = false)
    private UUID payerId;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "billing_record_id", foreignKey = @ForeignKey(name = "fk_payment_billing_record"))
    private BillingRecord billingRecord;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", length = 30, nullable = false)
    private PaymentMethod paymentMethod;

    @Column(name = "transaction_date", nullable = false)
    private LocalDate transactionDate;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "received_by", nullable = false, foreignKey = @ForeignKey(name = "fk_payment_received_by"))
    private Employee receivedBy;

    @Column(name = "reference_number", length = 100)
    private String referenceNumber;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "case_id", foreignKey = @ForeignKey(name = "fk_payment_case"))
    private Case caseReference;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "appointment_id", foreignKey = @ForeignKey(name = "fk_payment_appointment"))
    private Appointment appointment;

    @Column(name = "is_refund", nullable = false)
    private boolean isRefund = false;

    @Column(name = "currency", length = 10)
    private String currency = "USD";

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "created_by", foreignKey = @ForeignKey(name = "fk_payment_created_by"))
    private Employee createdBy;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "updated_by", foreignKey = @ForeignKey(name = "fk_payment_updated_by"))
    private Employee updatedBy;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum PayerType {
        PATIENT,
        INSURANCE,
        OTHER
    }

    public enum PaymentMethod {
        CASH,
        CREDIT_CARD,
        DEBIT_CARD,
        CHECK,
        INSURANCE_CLAIM,
        BANK_TRANSFER,
        ONLINE_PAYMENT,
        MOBILE_APP,
        OTHER
    }
}
