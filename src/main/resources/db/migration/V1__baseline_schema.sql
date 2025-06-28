create table if not exists flyway_schema_history
(
    installed_rank integer                 not null
        constraint flyway_schema_history_pk
            primary key,
    version        varchar(50),
    description    varchar(200)            not null,
    type           varchar(20)             not null,
    script         varchar(1000)           not null,
    checksum       integer,
    installed_by   varchar(100)            not null,
    installed_on   timestamp default now() not null,
    execution_time integer                 not null,
    success        boolean                 not null
);

alter table flyway_schema_history
    owner to postgres;

create index if not exists flyway_schema_history_s_idx
    on flyway_schema_history (success);

create table if not exists billing_records
(
    amount         numeric(10, 2) not null,
    balance        numeric(10, 2),
    paid_amount    numeric(10, 2),
    billing_date   timestamp(6)   not null,
    created_at     timestamp(6),
    updated_at     timestamp(6),
    appointment_id uuid,
    case_id        uuid,
    id             uuid           not null
        primary key,
    insurance_id   uuid,
    patient_id     uuid           not null,
    treatment_id   uuid           not null,
    cpt_code       varchar(20)    not null
        constraint billing_records_cpt_code_check
            check ((cpt_code)::text = ANY
                   ((ARRAY ['_97110'::character varying, '_97140'::character varying, '_97530'::character varying, '_97116'::character varying, '_97035'::character varying, '_97112'::character varying, '_99203'::character varying])::text[])),
    status         varchar(30)    not null
        constraint billing_records_status_check
            check ((status)::text = ANY
                   ((ARRAY ['PENDING'::character varying, 'SUBMITTED'::character varying, 'PAID'::character varying, 'PARTIALLY_PAID'::character varying, 'REJECTED'::character varying, 'WRITTEN_OFF'::character varying])::text[]))
);

alter table billing_records
    owner to postgres;

create table if not exists cases
(
    end_date                    date,
    start_date                  date,
    created_at                  timestamp(6),
    updated_at                  timestamp(6),
    priority                    varchar(10)
        constraint cases_priority_check
            check ((priority)::text = ANY
                   ((ARRAY ['HIGH'::character varying, 'MEDIUM'::character varying, 'LOW'::character varying])::text[])),
    clinic_id                   uuid,
    id                          uuid         not null
        primary key,
    patient_id                  uuid         not null,
    primary_practitioner_id     uuid         not null,
    supervising_practitioner_id uuid,
    diagnosis_code              varchar(20),
    status                      varchar(20)
        constraint cases_status_check
            check ((status)::text = ANY
                   ((ARRAY ['OPEN'::character varying, 'ON_HOLD'::character varying, 'CLOSED'::character varying])::text[])),
    case_type                   varchar(50)
        constraint cases_case_type_check
            check ((case_type)::text = ANY
                   ((ARRAY ['ACUTE'::character varying, 'CHRONIC'::character varying, 'POST_OP'::character varying, 'MAINTENANCE'::character varying, 'OTHER'::character varying])::text[])),
    referring_provider          varchar(100),
    title                       varchar(100) not null,
    description                 text,
    goals                       text,
    notes                       text,
    outcome_summary             text,
    treatment_plan              text
);

alter table cases
    owner to postgres;

create index if not exists idx_case_patient_id
    on cases (patient_id);

create index if not exists idx_case_status
    on cases (status);

create index if not exists idx_case_case_type
    on cases (case_type);

create index if not exists idx_case_diagnosis_code
    on cases (diagnosis_code);

create table if not exists contacts
(
    is_active               boolean      not null,
    referral_source         boolean      not null,
    created_at              timestamp(6),
    updated_at              timestamp(6),
    id                      uuid         not null
        primary key,
    alternate_phone         varchar(20),
    fax_number              varchar(20),
    npi_number              varchar(20),
    phone_number            varchar(20),
    zip_code                varchar(20),
    contact_type            varchar(50)  not null
        constraint contacts_contact_type_check
            check ((contact_type)::text = ANY
                   ((ARRAY ['PHYSICIAN'::character varying, 'LAWYER'::character varying, 'INSURANCE_REP'::character varying, 'ORGANIZATION_REP'::character varying, 'OTHER'::character varying])::text[])),
    country                 varchar(50),
    state                   varchar(50),
    city                    varchar(100),
    first_name              varchar(100) not null,
    job_title               varchar(100),
    last_name               varchar(100) not null,
    middle_name             varchar(100),
    relationship_to_patient varchar(100),
    email                   varchar(150),
    address_line1           varchar(255),
    address_line2           varchar(255),
    full_name               varchar(255),
    notes                   text,
    organization_name       varchar(255)
);

alter table contacts
    owner to postgres;

create table if not exists cpt_codes
(
    cost       numeric(10, 2),
    created_at timestamp(6),
    updated_at timestamp(6),
    id         uuid        not null
        primary key,
    code       varchar(20) not null
        unique
        constraint cpt_codes_code_check
            check ((code)::text = ANY
                   ((ARRAY ['_97110'::character varying, '_97140'::character varying, '_97530'::character varying, '_97116'::character varying, '_97035'::character varying, '_97112'::character varying, '_99203'::character varying])::text[])),
    category   varchar(100)
);

alter table cpt_codes
    owner to postgres;

create table if not exists insurances
(
    authorization_required boolean,
    is_active              boolean      not null,
    created_at             timestamp(6),
    updated_at             timestamp(6),
    id                     uuid         not null
        primary key,
    fax_number             varchar(20),
    phone_number           varchar(20),
    zip_code               varchar(20),
    country                varchar(50),
    insurance_type         varchar(50)
        constraint insurances_insurance_type_check
            check ((insurance_type)::text = ANY
                   ((ARRAY ['PRIVATE'::character varying, 'MEDICARE'::character varying, 'MEDICAID'::character varying, 'WORKERS_COMP'::character varying, 'OTHER'::character varying])::text[])),
    payer_id               varchar(50),
    state                  varchar(50),
    city                   varchar(100),
    claims_email           varchar(100),
    plan_name              varchar(100),
    name                   varchar(150) not null,
    address_line1          varchar(255),
    address_line2          varchar(255),
    notes                  text,
    website                text
);

alter table insurances
    owner to postgres;

create table if not exists message_recipients
(
    read_at        timestamp(6),
    id             uuid         not null
        primary key,
    message_id     uuid         not null,
    recipient_id   uuid         not null,
    recipient_type varchar(255) not null
        constraint message_recipients_recipient_type_check
            check ((recipient_type)::text = ANY
                   ((ARRAY ['USER'::character varying, 'PATIENT'::character varying, 'GROUP'::character varying, 'OTHER'::character varying])::text[]))
);

alter table message_recipients
    owner to postgres;

create table if not exists messages
(
    is_archived     boolean,
    is_draft        boolean     not null,
    is_important    boolean,
    is_read         boolean,
    created_at      timestamp(6),
    read_at         timestamp(6),
    sent_at         timestamp(6),
    updated_at      timestamp(6),
    id              uuid        not null
        primary key,
    parent_id       uuid,
    recipient_id    uuid        not null,
    related_case_id uuid,
    sender_id       uuid        not null,
    status          varchar(20)
        constraint messages_status_check
            check ((status)::text = ANY
                   ((ARRAY ['SENT'::character varying, 'QUEUED'::character varying, 'FAILED'::character varying])::text[])),
    delivery_method varchar(30)
        constraint messages_delivery_method_check
            check ((delivery_method)::text = ANY
                   ((ARRAY ['EMAIL'::character varying, 'SMS'::character varying, 'IN_APP'::character varying])::text[])),
    message_type    varchar(30)
        constraint messages_message_type_check
            check ((message_type)::text = ANY
                   ((ARRAY ['INTERNAL'::character varying, 'EMAIL'::character varying, 'SYSTEM_ALERT'::character varying, 'NOTIFICATION'::character varying])::text[])),
    recipient_type  varchar(30) not null
        constraint messages_recipient_type_check
            check ((recipient_type)::text = ANY
                   ((ARRAY ['EMPLOYEE'::character varying, 'PATIENT'::character varying, 'CONTACT'::character varying, 'GROUP'::character varying, 'OTHER'::character varying])::text[])),
    sender_type     varchar(30) not null
        constraint messages_sender_type_check
            check ((sender_type)::text = ANY
                   ((ARRAY ['EMPLOYEE'::character varying, 'PATIENT'::character varying, 'CONTACT'::character varying, 'GROUP'::character varying, 'OTHER'::character varying])::text[])),
    body            text,
    email_address   varchar(255),
    subject         varchar(255)
);

alter table messages
    owner to postgres;

create table if not exists message_attachments
(
    attachment_id uuid,
    message_id    uuid not null
        constraint fkj7twd218e2gqw9cmlhwvo1rth
            references messages
);

alter table message_attachments
    owner to postgres;

create table if not exists message_tags
(
    message_id uuid not null
        constraint fk7nkg5k4kukssnhst2ngxffxox
            references messages,
    tag        varchar(255)
);

alter table message_tags
    owner to postgres;

create table if not exists patients
(
    consent_signed          boolean      not null,
    date_of_birth           date,
    created_at              timestamp(6),
    updated_at              timestamp(6),
    gender                  varchar(10)
        constraint patients_gender_check
            check ((gender)::text = ANY
                   ((ARRAY ['MALE'::character varying, 'FEMALE'::character varying, 'OTHER'::character varying])::text[])),
    id                      uuid         not null
        primary key,
    insurance_id            uuid,
    emergency_contact_phone varchar(20),
    phone_number            varchar(20),
    status                  varchar(20)  not null
        constraint patients_status_check
            check ((status)::text = ANY
                   ((ARRAY ['ACTIVE'::character varying, 'INACTIVE'::character varying, 'ARCHIVED'::character varying])::text[])),
    zip_code                varchar(20),
    country                 varchar(50),
    preferred_language      varchar(50),
    state                   varchar(50),
    city                    varchar(100),
    emergency_contact_name  varchar(100),
    first_name              varchar(100) not null,
    last_name               varchar(100) not null,
    middle_name             varchar(100),
    email                   varchar(150),
    address_line1           varchar(255),
    address_line2           varchar(255),
    notes                   text,
    profile_photo_url       text
);

alter table patients
    owner to postgres;

create table if not exists patient_insurance
(
    effective_date  date,
    expiration_date date,
    is_active       boolean      not null,
    created_at      timestamp(6),
    updated_at      timestamp(6),
    id              uuid         not null
        primary key,
    insurance_id    uuid         not null,
    patient_id      uuid         not null
        constraint fk8v0f66oame3141w5y4cv3fnx4
            references patients,
    insurance_type  varchar(20)  not null
        constraint patient_insurance_insurance_type_check
            check ((insurance_type)::text = ANY
                   ((ARRAY ['PRIMARY'::character varying, 'SECONDARY'::character varying, 'TERTIARY'::character varying])::text[])),
    group_number    varchar(100),
    policy_number   varchar(100) not null
);

alter table patient_insurance
    owner to postgres;

create table if not exists roles
(
    created_at  timestamp(6),
    updated_at  timestamp(6),
    id          uuid        not null
        primary key,
    name        varchar(50) not null
        unique
        constraint roles_name_check
            check ((name)::text = ANY
                   ((ARRAY ['ADMIN'::character varying, 'MANAGER'::character varying, 'PHYSICAL_THERAPIST'::character varying, 'RECEPTIONIST'::character varying, 'BILLING_STAFF'::character varying, 'PATIENT'::character varying, 'OTHER'::character varying])::text[])),
    description varchar(255)
);

alter table roles
    owner to postgres;

create table if not exists employees
(
    date_of_birth  date,
    is_active      boolean      not null,
    login_attempts integer      not null,
    created_at     timestamp(6),
    last_login     timestamp(6),
    updated_at     timestamp(6),
    gender         varchar(10)
        constraint employees_gender_check
            check ((gender)::text = ANY
                   ((ARRAY ['MALE'::character varying, 'FEMALE'::character varying, 'OTHER'::character varying])::text[])),
    id             uuid         not null
        primary key,
    role_id        uuid         not null
        constraint fkah490190ww1q2a4piuv41hk6e
            references roles,
    phone          varchar(20),
    first_name     varchar(100) not null,
    last_name      varchar(100) not null,
    middle_name    varchar(100) not null,
    username       varchar(100) not null
        unique,
    email          varchar(150),
    password_hash  text         not null
);

alter table employees
    owner to postgres;

create table if not exists appointments
(
    created_at       timestamp(6),
    end_time         timestamp(6) not null,
    start_time       timestamp(6) not null,
    updated_at       timestamp(6),
    case_id          uuid,
    employee_id      uuid         not null
        constraint fkn9hov7hdkmkdpveiujpmq4sgh
            references employees,
    id               uuid         not null
        primary key,
    patient_id       uuid         not null,
    status           varchar(20)  not null
        constraint appointments_status_check
            check ((status)::text = ANY
                   ((ARRAY ['SCHEDULED'::character varying, 'COMPLETED'::character varying, 'CANCELLED'::character varying, 'NO_SHOW'::character varying, 'RESCHEDULED'::character varying])::text[])),
    appointment_type varchar(50)  not null
        constraint appointments_appointment_type_check
            check ((appointment_type)::text = ANY
                   ((ARRAY ['INITIAL_EVALUATION'::character varying, 'FOLLOW_UP'::character varying, 'TELEHEALTH'::character varying, 'CONSULTATION'::character varying, 'REEVALUATION'::character varying])::text[])),
    notes            varchar(500)
);

alter table appointments
    owner to postgres;

create table if not exists documents
(
    created_at     timestamp(6),
    updated_at     timestamp(6),
    uploaded_at    timestamp(6),
    appointment_id uuid,
    case_id        uuid,
    id             uuid         not null
        primary key,
    patient_id     uuid         not null,
    uploaded_by    uuid
        constraint fk413p1pxtefnxtnxq24o0bfhv4
            references employees,
    document_type  varchar(50)  not null
        constraint documents_document_type_check
            check ((document_type)::text = ANY
                   ((ARRAY ['INTAKE_FORM'::character varying, 'IMAGING'::character varying, 'REFERRAL'::character varying, 'MEDICAL_HISTORY'::character varying, 'LAB_REPORT'::character varying, 'TREATMENT_PLAN'::character varying, 'OTHER'::character varying])::text[])),
    file_type      varchar(100),
    description    varchar(500),
    file_name      varchar(255) not null,
    file_path      varchar(255) not null
);

alter table documents
    owner to postgres;

create table if not exists fax_logs
(
    is_confidential    boolean     not null,
    pages              integer,
    retries            integer,
    created_at         timestamp(6),
    received_at        timestamp(6),
    sent_at            timestamp(6),
    updated_at         timestamp(6),
    direction          varchar(10) not null
        constraint fax_logs_direction_check
            check ((direction)::text = ANY
                   ((ARRAY ['SENT'::character varying, 'RECEIVED'::character varying])::text[])),
    case_id            uuid
        constraint fk_fax_case
            references cases,
    document_id        uuid
        constraint fk_fax_document
            references documents,
    id                 uuid        not null
        primary key,
    sent_by_id         uuid
        constraint fk_fax_sent_by
            references employees,
    fax_number         varchar(20) not null,
    status             varchar(20) not null
        constraint fax_logs_status_check
            check ((status)::text = ANY
                   ((ARRAY ['SUCCESS'::character varying, 'FAILED'::character varying, 'IN_PROGRESS'::character varying, 'QUEUED'::character varying])::text[])),
    direction_type     varchar(50)
        constraint fax_logs_direction_type_check
            check ((direction_type)::text = ANY
                   ((ARRAY ['PATIENT_REFERRAL'::character varying, 'INSURANCE_CLAIM'::character varying, 'MEDICAL_RECORDS'::character varying, 'OTHER'::character varying])::text[])),
    external_reference varchar(100),
    recipient_name     varchar(100),
    sender_name        varchar(100),
    delivery_report    text,
    notes              text,
    subject            varchar(255)
);

alter table fax_logs
    owner to postgres;

create table if not exists fax_attachments
(
    attachment_id uuid,
    fax_log_id    uuid not null
        constraint fkd1pfsjeaf00pvgsq9a7pgivvl
            references fax_logs
);

alter table fax_attachments
    owner to postgres;

create table if not exists payment_logs
(
    amount            numeric(10, 2) not null,
    is_refund         boolean        not null,
    transaction_date  date           not null,
    created_at        timestamp(6),
    updated_at        timestamp(6),
    currency          varchar(10),
    appointment_id    uuid
        constraint fk_payment_appointment
            references appointments,
    billing_record_id uuid
        constraint fk_payment_billing_record
            references billing_records,
    case_id           uuid
        constraint fk_payment_case
            references cases,
    created_by        uuid
        constraint fk_payment_created_by
            references employees,
    id                uuid           not null
        primary key,
    payer_id          uuid           not null,
    received_by       uuid           not null
        constraint fk_payment_received_by
            references employees,
    updated_by        uuid
        constraint fk_payment_updated_by
            references employees,
    payer_type        varchar(20)    not null
        constraint payment_logs_payer_type_check
            check ((payer_type)::text = ANY
                   ((ARRAY ['PATIENT'::character varying, 'INSURANCE'::character varying, 'OTHER'::character varying])::text[])),
    payment_method    varchar(30)    not null
        constraint payment_logs_payment_method_check
            check ((payment_method)::text = ANY
                   ((ARRAY ['CASH'::character varying, 'CREDIT_CARD'::character varying, 'DEBIT_CARD'::character varying, 'CHECK'::character varying, 'INSURANCE_CLAIM'::character varying, 'BANK_TRANSFER'::character varying, 'ONLINE_PAYMENT'::character varying, 'MOBILE_APP'::character varying, 'OTHER'::character varying])::text[])),
    reference_number  varchar(100),
    notes             text,
    constraint uk_payment_reference_amount
        unique (reference_number, amount)
);

alter table payment_logs
    owner to postgres;

create table if not exists progress_notes
(
    created_at     timestamp(6),
    note_date      timestamp(6) not null,
    updated_at     timestamp(6),
    appointment_id uuid,
    case_id        uuid,
    employee_id    uuid         not null
        constraint fkp686saj3mp0xl7u5m3w2hbvir
            references employees,
    id             uuid         not null
        primary key,
    patient_id     uuid         not null,
    note_content   text         not null
);

alter table progress_notes
    owner to postgres;

create table if not exists treatments
(
    duration_minutes     integer,
    effectiveness_rating integer,
    created_at           timestamp(6),
    performed_at         timestamp(6) not null,
    updated_at           timestamp(6),
    appointment_id       uuid,
    case_id              uuid,
    employee_id          uuid         not null
        constraint fk3s6eygv0a4wts5hk7mh7iayvu
            references employees,
    id                   uuid         not null
        primary key,
    patient_id           uuid         not null,
    status               varchar(20)  not null
        constraint treatments_status_check
            check ((status)::text = ANY
                   ((ARRAY ['COMPLETED'::character varying, 'SKIPPED'::character varying, 'CANCELLED'::character varying, 'RESCHEDULED'::character varying])::text[])),
    treatment_type       varchar(50)  not null
        constraint treatments_treatment_type_check
            check ((treatment_type)::text = ANY
                   ((ARRAY ['MANUAL_THERAPY'::character varying, 'THERAPEUTIC_EXERCISE'::character varying, 'ULTRASOUND'::character varying, 'ELECTRICAL_STIMULATION'::character varying, 'HEAT'::character varying, 'ICE'::character varying, 'EDUCATION'::character varying, 'TELEHEALTH_SESSION'::character varying, 'OTHER'::character varying])::text[])),
    notes                text
);

alter table treatments
    owner to postgres;

