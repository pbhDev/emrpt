CREATE TABLE cases
(
    id                          UUID         NOT NULL,
    patient_id                  UUID         NOT NULL,
    primary_practitioner_id     UUID         NOT NULL,
    supervising_practitioner_id UUID,
    clinic_id                   UUID,
    title                       VARCHAR(100) NOT NULL,
    description                 TEXT,
    diagnosis_code              VARCHAR(20),
    case_type                   VARCHAR(50),
    priority                    VARCHAR(10),
    status                      VARCHAR(20),
    start_date                  date,
    end_date                    date,
    referring_provider          VARCHAR(100),
    goals                       TEXT,
    treatment_plan              TEXT,
    outcome_summary             TEXT,
    notes                       TEXT,
    created_at                  TIMESTAMP WITHOUT TIME ZONE,
    updated_at                  TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_cases PRIMARY KEY (id)
);

CREATE INDEX idx_case_case_type ON cases (case_type);

CREATE INDEX idx_case_diagnosis_code ON cases (diagnosis_code);

CREATE INDEX idx_case_patient_id ON cases (patient_id);

CREATE INDEX idx_case_status ON cases (status);

CREATE INDEX gin_case_text_search_idx ON cases
    USING GIN (
               to_tsvector('english', coalesce(description, '') || ' ' || coalesce(goals, '') || ' ' || coalesce(treatment_plan, ''))
        );
