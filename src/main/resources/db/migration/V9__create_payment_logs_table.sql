CREATE TABLE payment_logs
(
    id                UUID           NOT NULL,
    payer_type        VARCHAR(20)    NOT NULL,
    payer_id          UUID           NOT NULL,
    billing_record_id UUID,
    amount            DECIMAL(10, 2) NOT NULL,
    payment_method    VARCHAR(30)    NOT NULL,
    transaction_date  date           NOT NULL,
    received_by       UUID           NOT NULL,
    reference_number  VARCHAR(100),
    notes             TEXT,
    case_id           UUID,
    appointment_id    UUID,
    is_refund         BOOLEAN        NOT NULL,
    currency          VARCHAR(10),
    created_by        UUID,
    updated_by        UUID,
    created_at        TIMESTAMP WITHOUT TIME ZONE,
    updated_at        TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_payment_logs PRIMARY KEY (id)
);

ALTER TABLE payment_logs
    ADD CONSTRAINT uk_payment_reference_amount UNIQUE (reference_number, amount);

ALTER TABLE payment_logs
    ADD CONSTRAINT FK_PAYMENT_APPOINTMENT FOREIGN KEY (appointment_id) REFERENCES appointments (id);

ALTER TABLE payment_logs
    ADD CONSTRAINT FK_PAYMENT_BILLING_RECORD FOREIGN KEY (billing_record_id) REFERENCES billing_records (id);

ALTER TABLE payment_logs
    ADD CONSTRAINT FK_PAYMENT_CASE FOREIGN KEY (case_id) REFERENCES cases (id);

ALTER TABLE payment_logs
    ADD CONSTRAINT FK_PAYMENT_CREATED_BY FOREIGN KEY (created_by) REFERENCES employees (id);

ALTER TABLE payment_logs
    ADD CONSTRAINT FK_PAYMENT_RECEIVED_BY FOREIGN KEY (received_by) REFERENCES employees (id);

ALTER TABLE payment_logs
    ADD CONSTRAINT FK_PAYMENT_UPDATED_BY FOREIGN KEY (updated_by) REFERENCES employees (id);