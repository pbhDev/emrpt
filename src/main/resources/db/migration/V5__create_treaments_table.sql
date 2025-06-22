CREATE TABLE treatments
(
    id                   UUID        NOT NULL,
    patient_id           UUID        NOT NULL,
    employee_id          UUID        NOT NULL,
    appointment_id       UUID,
    case_id              UUID,
    treatment_type       VARCHAR(50) NOT NULL,
    status               VARCHAR(20) NOT NULL,
    notes                TEXT,
    duration_minutes     INTEGER,
    effectiveness_rating INTEGER,
    performed_at         TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    created_at           TIMESTAMP WITHOUT TIME ZONE,
    updated_at           TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_treatments PRIMARY KEY (id)
);

ALTER TABLE treatments
    ADD CONSTRAINT FK_TREATMENTS_ON_EMPLOYEE FOREIGN KEY (employee_id) REFERENCES employees (id);