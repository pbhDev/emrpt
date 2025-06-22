CREATE TABLE patients
(
    id                      UUID         NOT NULL,
    first_name              VARCHAR(100) NOT NULL,
    last_name               VARCHAR(100) NOT NULL,
    date_of_birth           date         NOT NULL,
    gender                  VARCHAR(20),
    phone_number            VARCHAR(20),
    email                   VARCHAR(150),
    address_line1           VARCHAR(255),
    address_line2           VARCHAR(255),
    city                    VARCHAR(100),
    state                   VARCHAR(50),
    zip_code                VARCHAR(20),
    country                 VARCHAR(50),
    emergency_contact_name  VARCHAR(255),
    emergency_contact_phone VARCHAR(255),
    insurance_id            UUID,
    is_active               BOOLEAN,
    created_at              TIMESTAMP WITHOUT TIME ZONE,
    updated_at              TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_patients PRIMARY KEY (id)
);