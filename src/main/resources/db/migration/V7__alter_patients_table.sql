ALTER TABLE patients
    ADD address_line1 VARCHAR(255);

ALTER TABLE patients
    ADD address_line2 VARCHAR(255);

ALTER TABLE patients
    ADD city VARCHAR(100);

ALTER TABLE patients
    ADD country VARCHAR(50);

ALTER TABLE patients
    ADD emergency_contact_name VARCHAR(100);

ALTER TABLE patients
    ADD emergency_contact_phone VARCHAR(20);

ALTER TABLE patients
    ADD insurance_id UUID;

ALTER TABLE patients
    ADD phone_number VARCHAR(20);

ALTER TABLE patients
    ADD state VARCHAR(50);

ALTER TABLE patients
    ADD zip_code VARCHAR(20);


