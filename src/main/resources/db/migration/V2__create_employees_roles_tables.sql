CREATE TABLE employees
(
    id             UUID         NOT NULL,
    first_name     VARCHAR(100) NOT NULL,
    last_name      VARCHAR(100) NOT NULL,
    username       VARCHAR(100) NOT NULL,
    password_hash  TEXT         NOT NULL,
    last_login     TIMESTAMP WITHOUT TIME ZONE,
    login_attempts INTEGER      NOT NULL,
    date_of_birth  date,
    email          VARCHAR(150),
    phone          VARCHAR(20),
    gender         VARCHAR(10),
    role_id        UUID         NOT NULL,
    is_active      BOOLEAN      NOT NULL,
    created_at     TIMESTAMP WITHOUT TIME ZONE,
    updated_at     TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_employees PRIMARY KEY (id)
);

CREATE TABLE roles
(
    id          UUID        NOT NULL,
    name        VARCHAR(50) NOT NULL,
    description VARCHAR(255),
    created_at  TIMESTAMP WITHOUT TIME ZONE,
    updated_at  TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_roles PRIMARY KEY (id)
);

ALTER TABLE employees
    ADD CONSTRAINT uc_employees_username UNIQUE (username);

ALTER TABLE roles
    ADD CONSTRAINT uc_roles_name UNIQUE (name);

ALTER TABLE employees
    ADD CONSTRAINT FK_EMPLOYEES_ON_ROLE FOREIGN KEY (role_id) REFERENCES roles (id);