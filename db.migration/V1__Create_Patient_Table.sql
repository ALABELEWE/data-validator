CREATE SEQUENCE IF NOT EXISTS patient_id_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE patient
(
    patient_id              BIGINT       NOT NULL,
    first_name              VARCHAR(100) NOT NULL,
    middle_name             VARCHAR(100) NOT NULL,
    last_name               VARCHAR(100) NOT NULL,
    age                     INTEGER      NOT NULL,
    email                   VARCHAR(100) NOT NULL,
    pre_existing_conditions TEXT[],
    consent_given           BOOLEAN,
    policy_number           INTEGER,
    registration_date       date,
    date_of_birth           date,
    blood_type              VARCHAR(255),
    insurer_id              VARCHAR(255),
    ssn                     VARCHAR(255),
    created_at              TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW() NOT NULL,
    modified_date           TIMESTAMP WITHOUT TIME ZONE,
    name                    VARCHAR(255),
    street_address          VARCHAR(255),
    city                    VARCHAR(255),
    state                   VARCHAR(255),
    zip_code                VARCHAR(255),
    CONSTRAINT pk_patient PRIMARY KEY (patient_id)
);