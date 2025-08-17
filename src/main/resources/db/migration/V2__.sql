ALTER TABLE patients
    ADD primary_care_physician_id UUID;

ALTER TABLE patients
    ADD CONSTRAINT FK_PATIENTS_ON_PRIMARY_CARE_PHYSICIAN FOREIGN KEY (primary_care_physician_id) REFERENCES contacts (id);

ALTER TABLE employees
    ALTER COLUMN login_attempts DROP NOT NULL;

ALTER TABLE employees
    ALTER COLUMN middle_name DROP NOT NULL;