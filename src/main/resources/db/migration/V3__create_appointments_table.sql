CREATE TABLE appointments
(
    id               UUID        NOT NULL,
    employee_id      UUID        NOT NULL,
    patient_id       UUID        NOT NULL,
    case_id          UUID,
    appointment_type VARCHAR(50) NOT NULL,
    status           VARCHAR(20) NOT NULL,
    start_time       TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    end_time         TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    notes            VARCHAR(500),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_appointments PRIMARY KEY (id)
);


ALTER TABLE employees
    ADD CONSTRAINT uc_employees_username UNIQUE (username);

ALTER TABLE roles
    ADD CONSTRAINT uc_roles_name UNIQUE (name);

ALTER TABLE appointments
    ADD CONSTRAINT FK_APPOINTMENTS_ON_EMPLOYEE FOREIGN KEY (employee_id) REFERENCES employees (id);

ALTER TABLE employees
    ADD CONSTRAINT FK_EMPLOYEES_ON_ROLE FOREIGN KEY (role_id) REFERENCES roles (id);