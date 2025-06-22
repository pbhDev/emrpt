CREATE TABLE billing_records
(
    id             UUID           NOT NULL,
    patient_id     UUID           NOT NULL,
    treatment_id   UUID           NOT NULL,
    appointment_id UUID,
    case_id        UUID,
    cpt_code       VARCHAR(20)    NOT NULL,
    insurance_id   UUID,
    amount         DECIMAL(10, 2) NOT NULL,
    paid_amount    DECIMAL(10, 2),
    balance        DECIMAL(10, 2),
    status         VARCHAR(30)    NOT NULL,
    billing_date   TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    created_at     TIMESTAMP WITHOUT TIME ZONE,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_billing_records PRIMARY KEY (id)
);

CREATE TABLE cpt_codes
(
    id         UUID        NOT NULL,
    code       VARCHAR(20) NOT NULL,
    category   VARCHAR(100),
    cost       DECIMAL(10, 2),
    created_at TIMESTAMP WITHOUT TIME ZONE,
    updated_at TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_cpt_codes PRIMARY KEY (id)
);

CREATE TABLE documents
(
    id             UUID         NOT NULL,
    patient_id     UUID         NOT NULL,
    uploaded_by    UUID,
    appointment_id UUID,
    case_id        UUID,
    file_name      VARCHAR(255) NOT NULL,
    file_type      VARCHAR(100),
    file_path      VARCHAR(255) NOT NULL,
    document_type  VARCHAR(50)  NOT NULL,
    description    VARCHAR(500),
    uploaded_at    TIMESTAMP WITHOUT TIME ZONE,
    created_at     TIMESTAMP WITHOUT TIME ZONE,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_documents PRIMARY KEY (id)
);

CREATE TABLE insurances
(
    id                     UUID         NOT NULL,
    name                   VARCHAR(150) NOT NULL,
    plan_name              VARCHAR(100),
    insurance_type         VARCHAR(50),
    payer_id               VARCHAR(50),
    authorization_required BOOLEAN,
    claims_email           VARCHAR(100),
    phone_number           VARCHAR(20),
    fax_number             VARCHAR(20),
    website                TEXT,
    address_line1          VARCHAR(255),
    address_line2          VARCHAR(255),
    city                   VARCHAR(100),
    state                  VARCHAR(50),
    zip_code               VARCHAR(20),
    country                VARCHAR(50),
    notes                  TEXT,
    is_active              BOOLEAN      NOT NULL,
    created_at             TIMESTAMP WITHOUT TIME ZONE,
    updated_at             TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_insurances PRIMARY KEY (id)
);

CREATE TABLE patient_insurance
(
    id              UUID         NOT NULL,
    patient_id      UUID         NOT NULL,
    insurance_id    UUID         NOT NULL,
    insurance_type  VARCHAR(20)  NOT NULL,
    policy_number   VARCHAR(100) NOT NULL,
    group_number    VARCHAR(100),
    is_active       BOOLEAN      NOT NULL,
    effective_date  date,
    expiration_date date,
    created_at      TIMESTAMP WITHOUT TIME ZONE,
    updated_at      TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_patient_insurance PRIMARY KEY (id)
);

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

ALTER TABLE patients
    ADD address VARCHAR(200);

ALTER TABLE patients
    ADD consent_signed BOOLEAN;

ALTER TABLE patients
    ADD middle_name VARCHAR(100);

ALTER TABLE patients
    ADD notes TEXT;

ALTER TABLE patients
    ADD phone VARCHAR(20);

ALTER TABLE patients
    ADD preferred_language VARCHAR(50);

ALTER TABLE patients
    ADD profile_photo_url TEXT;

ALTER TABLE patients
    ALTER COLUMN consent_signed SET NOT NULL;

ALTER TABLE cpt_codes
    ADD CONSTRAINT uc_cpt_codes_code UNIQUE (code);

ALTER TABLE documents
    ADD CONSTRAINT FK_DOCUMENTS_ON_UPLOADED_BY FOREIGN KEY (uploaded_by) REFERENCES employees (id);

ALTER TABLE patient_insurance
    ADD CONSTRAINT FK_PATIENT_INSURANCE_ON_PATIENT FOREIGN KEY (patient_id) REFERENCES patients (id);

ALTER TABLE treatments
    ADD CONSTRAINT FK_TREATMENTS_ON_EMPLOYEE FOREIGN KEY (employee_id) REFERENCES employees (id);

ALTER TABLE patients
DROP
COLUMN address_line1;

ALTER TABLE patients
DROP
COLUMN address_line2;

ALTER TABLE patients
DROP
COLUMN city;

ALTER TABLE patients
DROP
COLUMN country;

ALTER TABLE patients
DROP
COLUMN emergency_contact_name;

ALTER TABLE patients
DROP
COLUMN emergency_contact_phone;

ALTER TABLE patients
DROP
COLUMN insurance_id;

ALTER TABLE patients
DROP
COLUMN phone_number;

ALTER TABLE patients
DROP
COLUMN state;

ALTER TABLE patients
DROP
COLUMN zip_code;

ALTER TABLE patients
    ALTER COLUMN date_of_birth DROP NOT NULL;

ALTER TABLE patients
ALTER
COLUMN status TYPE VARCHAR(20) USING (status::VARCHAR(20));