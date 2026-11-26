-- HSYD201-1 FA2: Clinic Appointment Management System
CREATE DATABASE IF NOT EXISTS clinic_appointments
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE clinic_appointments;

CREATE TABLE IF NOT EXISTS appointments (
    appointment_id INT NOT NULL AUTO_INCREMENT,
    patient_name VARCHAR(100) NOT NULL,
    patient_surname VARCHAR(100) NOT NULL,
    patient_phone VARCHAR(25) NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    reason VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (appointment_id),
    UNIQUE KEY uq_slot (appointment_date, appointment_time),
    INDEX idx_appointment_datetime (appointment_date, appointment_time)
) ENGINE=InnoDB;

-- Optional sample rows for testing. Remove these if you need an empty table.
INSERT INTO appointments
(patient_name, patient_surname, patient_phone, appointment_date, appointment_time, reason)
SELECT 'Sample', 'Patient', '0215550100', '2026-11-02', '09:30:00', 'Routine consultation'
WHERE NOT EXISTS (SELECT 1 FROM appointments WHERE patient_phone='0215550100'
                  AND appointment_date='2026-11-02' AND appointment_time='09:30:00');
