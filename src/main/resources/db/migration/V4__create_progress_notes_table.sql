CREATE TABLE progress_notes
(
    id             UUID NOT NULL,
    patient_id     UUID NOT NULL,
    employee_id    UUID NOT NULL,
    appointment_id UUID,
    case_id        UUID,
    note_content   TEXT NOT NULL,
    note_date      TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    created_at     TIMESTAMP WITHOUT TIME ZONE,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_progress_notes PRIMARY KEY (id)
);

ALTER TABLE progress_notes
    ADD CONSTRAINT FK_PROGRESS_NOTES_ON_EMPLOYEE FOREIGN KEY (employee_id) REFERENCES employees (id);