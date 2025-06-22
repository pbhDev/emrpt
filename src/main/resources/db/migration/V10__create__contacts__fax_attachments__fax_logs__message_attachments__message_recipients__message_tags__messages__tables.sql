CREATE TABLE contacts
(
    id                      UUID         NOT NULL,
    first_name              VARCHAR(100) NOT NULL,
    middle_name             VARCHAR(100),
    last_name               VARCHAR(100) NOT NULL,
    full_name               VARCHAR(255),
    contact_type            VARCHAR(50)  NOT NULL,
    organization_name       VARCHAR(255),
    job_title               VARCHAR(100),
    email                   VARCHAR(150),
    phone_number            VARCHAR(20),
    alternate_phone         VARCHAR(20),
    fax_number              VARCHAR(20),
    address_line1           VARCHAR(255),
    address_line2           VARCHAR(255),
    city                    VARCHAR(100),
    state                   VARCHAR(50),
    zip_code                VARCHAR(20),
    country                 VARCHAR(50),
    notes                   TEXT,
    is_active               BOOLEAN      NOT NULL,
    npi_number              VARCHAR(20),
    referral_source         BOOLEAN      NOT NULL,
    relationship_to_patient VARCHAR(100),
    created_at              TIMESTAMP WITHOUT TIME ZONE,
    updated_at              TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_contacts PRIMARY KEY (id)
);

CREATE TABLE fax_attachments
(
    fax_log_id    UUID NOT NULL,
    attachment_id UUID
);

CREATE TABLE fax_logs
(
    id                 UUID        NOT NULL,
    direction          VARCHAR(10) NOT NULL,
    status             VARCHAR(20) NOT NULL,
    fax_number         VARCHAR(20) NOT NULL,
    recipient_name     VARCHAR(100),
    sender_name        VARCHAR(100),
    subject            VARCHAR(255),
    document_id        UUID,
    case_id            UUID,
    sent_by_id         UUID,
    pages              INTEGER,
    sent_at            TIMESTAMP WITHOUT TIME ZONE,
    received_at        TIMESTAMP WITHOUT TIME ZONE,
    delivery_report    TEXT,
    retries            INTEGER,
    notes              TEXT,
    direction_type     VARCHAR(50),
    external_reference VARCHAR(100),
    is_confidential    BOOLEAN     NOT NULL,
    created_at         TIMESTAMP WITHOUT TIME ZONE,
    updated_at         TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_fax_logs PRIMARY KEY (id)
);

CREATE TABLE message_attachments
(
    message_id    UUID NOT NULL,
    attachment_id UUID
);

CREATE TABLE message_recipients
(
    id             UUID         NOT NULL,
    message_id     UUID         NOT NULL,
    recipient_id   UUID         NOT NULL,
    recipient_type VARCHAR(255) NOT NULL,
    read_at        TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_message_recipients PRIMARY KEY (id)
);

CREATE TABLE message_tags
(
    message_id UUID NOT NULL,
    tag        VARCHAR(255)
);

CREATE TABLE messages
(
    id              UUID        NOT NULL,
    subject         VARCHAR(255),
    body            TEXT,
    sender_id       UUID        NOT NULL,
    sender_type     VARCHAR(30) NOT NULL,
    recipient_id    UUID        NOT NULL,
    recipient_type  VARCHAR(30) NOT NULL,
    sent_at         TIMESTAMP WITHOUT TIME ZONE,
    read_at         TIMESTAMP WITHOUT TIME ZONE,
    is_read         BOOLEAN,
    is_archived     BOOLEAN,
    is_important    BOOLEAN,
    message_type    VARCHAR(30),
    delivery_method VARCHAR(30),
    status          VARCHAR(20),
    related_case_id UUID,
    parent_id       UUID,
    email_address   VARCHAR(255),
    is_draft        BOOLEAN     NOT NULL,
    created_at      TIMESTAMP WITHOUT TIME ZONE,
    updated_at      TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_messages PRIMARY KEY (id)
);

ALTER TABLE fax_logs
    ADD CONSTRAINT FK_FAX_CASE FOREIGN KEY (case_id) REFERENCES cases (id);

ALTER TABLE fax_logs
    ADD CONSTRAINT FK_FAX_DOCUMENT FOREIGN KEY (document_id) REFERENCES documents (id);

ALTER TABLE fax_logs
    ADD CONSTRAINT FK_FAX_SENT_BY FOREIGN KEY (sent_by_id) REFERENCES employees (id);

ALTER TABLE fax_attachments
    ADD CONSTRAINT fk_fax_attachments_on_fax_log FOREIGN KEY (fax_log_id) REFERENCES fax_logs (id);

ALTER TABLE message_attachments
    ADD CONSTRAINT fk_message_attachments_on_message FOREIGN KEY (message_id) REFERENCES messages (id);

ALTER TABLE message_tags
    ADD CONSTRAINT fk_message_tags_on_message FOREIGN KEY (message_id) REFERENCES messages (id);