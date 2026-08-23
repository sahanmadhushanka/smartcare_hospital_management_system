<<<<<<< HEAD
DROP DATABASE IF EXISTS smartcare_db;
=======
>>>>>>> origin/rumesha-treatment-laboratory-and-billing-APIs
CREATE DATABASE IF NOT EXISTS smartcare_db;
USE smartcare_db;

-- Base Person Table
CREATE TABLE persons (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         first_name VARCHAR(50) NOT NULL,
                         last_name VARCHAR(50) NOT NULL,
                         gender VARCHAR(10) CHECK (gender IN ('Male', 'Female', 'Other')),
                         address TEXT,
                         email VARCHAR(100) UNIQUE,
                         phone_number VARCHAR(15) NOT NULL,
                         date_of_birth DATE
);

-- Departments Table
CREATE TABLE departments (
                             id BIGINT AUTO_INCREMENT PRIMARY KEY,
                             name VARCHAR(100) NOT NULL,
                             location VARCHAR(100) NOT NULL,
                             description TEXT,
                             head_doctor_id BIGINT NULL -- Set FK after Doctors table creation
);

-- Doctors Table
CREATE TABLE doctors (
                         id BIGINT PRIMARY KEY,
                         department_id BIGINT,
                         specialization VARCHAR(100) NOT NULL,
                         qualification VARCHAR(100),
                         consultation_fee DECIMAL(10,2) CHECK (consultation_fee > 0),
                         FOREIGN KEY (id) REFERENCES persons(id) ON DELETE CASCADE,
                         FOREIGN KEY (department_id) REFERENCES departments(id) ON DELETE SET NULL
);

-- Department Head Foreign Key Constraint Add
ALTER TABLE departments
    ADD CONSTRAINT fk_dept_head
        FOREIGN KEY (head_doctor_id) REFERENCES doctors(id) ON DELETE SET NULL;

-- Patients Table
CREATE TABLE patients (
                          id BIGINT PRIMARY KEY,
                          blood_group VARCHAR(5),
                          emergency_contact VARCHAR(15) NOT NULL,
                          FOREIGN KEY (id) REFERENCES persons(id) ON DELETE CASCADE
);

-- Rooms Table
CREATE TABLE rooms (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       room_number VARCHAR(20) UNIQUE NOT NULL,
                       bed_number VARCHAR(20) NOT NULL,
                       room_type VARCHAR(50) CHECK (room_type IN ('General Ward', 'Private Room', 'ICU')),
                       is_available BOOLEAN DEFAULT TRUE,
                       daily_rate DECIMAL(10,2) NOT NULL
);

-- Admissions Table
CREATE TABLE admissions (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            patient_id BIGINT NOT NULL,
                            room_id BIGINT NOT NULL,
                            admit_date DATETIME NOT NULL,
                            discharge_date DATETIME,
                            status VARCHAR(20) DEFAULT 'ADMITTED' CHECK (status IN ('ADMITTED', 'DISCHARGED')),
                            FOREIGN KEY (patient_id) REFERENCES patients(id),
                            FOREIGN KEY (room_id) REFERENCES rooms(id)
);

-- Appointments Table
CREATE TABLE appointments (
                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              patient_id BIGINT NOT NULL,
                              doctor_id BIGINT NOT NULL,
                              appointment_date DATE NOT NULL,
                              appointment_time TIME NOT NULL,
                              consultation_room VARCHAR(20),
                              status VARCHAR(20) DEFAULT 'BOOKED' CHECK (status IN ('BOOKED', 'CANCELLED', 'COMPLETED')),
                              FOREIGN KEY (patient_id) REFERENCES patients(id),
                              FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);

-- Treatments Table
CREATE TABLE treatments (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            appointment_id BIGINT UNIQUE,
                            patient_id BIGINT NOT NULL,
                            doctor_id BIGINT NOT NULL,
                            diagnosis TEXT NOT NULL,
                            prescription TEXT NOT NULL,
                            treatment_notes TEXT,
                            treatment_date DATETIME DEFAULT CURRENT_TIMESTAMP,
                            FOREIGN KEY (appointment_id) REFERENCES appointments(id),
                            FOREIGN KEY (patient_id) REFERENCES patients(id),
                            FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);

-- Lab Tests Table
CREATE TABLE lab_tests (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           patient_id BIGINT NOT NULL,
                           doctor_id BIGINT,
                           test_name VARCHAR(100) NOT NULL,
                           test_cost DECIMAL(10,2) NOT NULL,
                           test_date DATE NOT NULL,
                           result TEXT,
                           technician_name VARCHAR(100),
                           status VARCHAR(20) DEFAULT 'PENDING' CHECK (status IN ('PENDING', 'COMPLETED')),
                           FOREIGN KEY (patient_id) REFERENCES patients(id),
                           FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);

-- Billing Table
CREATE TABLE bills (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       patient_id BIGINT NOT NULL,
                       bill_date DATETIME DEFAULT CURRENT_TIMESTAMP,
                       consultation_charge DECIMAL(10,2) DEFAULT 0.00,
                       room_charge DECIMAL(10,2) DEFAULT 0.00,
                       lab_charge DECIMAL(10,2) DEFAULT 0.00,
                       medicine_charge DECIMAL(10,2) DEFAULT 0.00,
                       total_amount DECIMAL(10,2) NOT NULL,
                       payment_status VARCHAR(20) DEFAULT 'UNPAID' CHECK (payment_status IN ('UNPAID', 'PAID')),
                       payment_method VARCHAR(20) CHECK (payment_method IN ('CASH', 'CARD', 'INSURANCE', 'ONLINE')),
                       FOREIGN KEY (patient_id) REFERENCES patients(id)
);

-- sample data
-- TASK 05: DATA INSERTION

-- Insert Persons (6 Doctors, 14 Patients)
INSERT INTO persons (first_name, last_name, gender, address, email, phone_number, date_of_birth) VALUES
<<<<<<< HEAD
								 ('Komal', 'Sharma', 'Male', 'No. 12, Main Street, Colombo', 'komal@gmail.com', '0771234567', '1980-05-15'),
								 ('Nimal', 'Perera', 'Male', 'No. 45, Temple Road, Kandy', 'nimal@gmail.com', '0712345678', '1975-08-20'),
								 ('Sunil', 'Fernando', 'Male', 'Galle Road, Matara', 'sunil@gmail.com', '0753456789', '1982-11-12'),
								 ('Anusha', 'Silva', 'Female', 'Station Road, Negombo', 'anusha@gmail.com', '0784567890', '1988-03-25'),
								 ('Kasun', 'Rajapaksha', 'Male', 'Kandy Road, Kurunegala', 'kasun@gmail.com', '0725678901', '1990-07-30'),
								 ('Dilani', 'Jayasinghe', 'Female', 'Hospital Road, Jaffna', 'dilani@gmail.com', '0766789012', '1985-01-10'),
								-- Patients
								 ('Kamal', 'Gunaratne', 'Male', '1st Cross Street, Colombo', 'kamal@gmail.com', '0701112223', '1995-02-14'),
								 ('Saman', 'Kumara', 'Male', 'High Level Road, Maharagama', 'saman@gmail.com', '0712223334', '1989-06-18'),
								 ('Ruwan', 'Liyanage', 'Male', 'Lake Road, Anuradhapura', 'ruwan@gmail.com', '0723334445', '2000-09-05'),
								 ('Mani', 'Somasundaram', 'Male', 'Main Street, Batticaloa', 'mani@gmail.com', '0754445556', '1978-12-01'),
								 ('Fatima', 'Rizwan', 'Female', 'Mosque Road, Kalutara', 'fatima@gmail.com', '0765556667', '1992-04-22'),
								 ('Nirosha', 'Devi', 'Female', 'Sea Street, Galle', 'nirosha@gmail.com', '0776667778', '1984-10-15'),
								 ('Pradeep', 'Chandana', 'Male', 'By-pass Road, Ratnapura', 'pradeep@gmail.com', '0787778889', '1968-05-08'),
								 ('Champa', 'Ranasinghe', 'Female', 'Green Lane, Gampaha', 'champa@gmail.com', '0718889990', '1973-01-30'),
								 ('Dinesh', 'Priyantha', 'Male', 'New Road, Badulla', 'dinesh@gmail.com', '0729990001', '1998-11-11'),
								 ('Sanduni', 'Fernando', 'Female', 'Beach Road, Panadura', 'sanduni@gmail.com', '0750001112', '2002-08-19'),
								 ('Nuwan', 'Thushara', 'Male', 'Park Road, Nuwara Eliya', 'nuwan@gmail.com', '0761112223', '1981-03-03'),
								 ('Gayani', 'Wickramasinghe', 'Female', 'Station Road, Kegalle', 'gayani@gmail.com', '0772223334', '1993-07-27'),
								 ('Tharindu', 'Bandara', 'Male', 'Kandy Road, Matale', 'tharindu@gmail.com', '0783334445', '1987-12-14'),
								 ('Ishara', 'Madushani', 'Female', 'Main Street, Hambantota', 'ishara@gmail.com', '0704445556', '1996-09-09');

-- Insert Departments 
INSERT INTO departments (name, location, description) VALUES
								  ('Cardiology', 'Building A - 2nd Floor', 'cardiovascular system management'),
								  ('Pediatrics', 'Building B - 1st Floor', 'children, and adolescents'),
								  ('General Medicine', 'Building A - Ground Floor', 'General adult healthcare and diagnosis'),
								  ('Orthopedics', 'Building C - 1st Floor', 'Musculoskeletal system disorders'),
								  ('Radiology', 'Building B - Ground Floor', 'Medical imaging and diagnostics');

-- Insert Doctors 
INSERT INTO doctors (id, department_id, specialization, qualification, consultation_fee) VALUES
								 (1, 1, 'Cardiologist', 'MBBS, MD ', 3500.00),
								 (2, 2, 'Pediatrician', 'MBBS, DCH', 2500.00),
								 (3, 3, 'General Physician', 'MBBS', 2000.00),
								 (4, 4, 'Orthopedic Surgeon', 'MBBS, MS ', 3000.00),
								 (5, 5, 'Radiologist', 'MBBS, MD ', 2800.00),
								 (6, 1, 'Interventional Cardiologist', 'MBBS, MD, FRCP', 4000.00);
=======
                                                                                                     ('Komal', 'Sharma', 'Male', 'No. 12, Main Street, Colombo', 'komal@gmail.com', '0771234567', '1980-05-15'),
                                                                                                     ('Nimal', 'Perera', 'Male', 'No. 45, Temple Road, Kandy', 'nimal@gmail.com', '0712345678', '1975-08-20'),
                                                                                                     ('Sunil', 'Fernando', 'Male', 'Galle Road, Matara', 'sunil@gmail.com', '0753456789', '1982-11-12'),
                                                                                                     ('Anusha', 'Silva', 'Female', 'Station Road, Negombo', 'anusha@gmail.com', '0784567890', '1988-03-25'),
                                                                                                     ('Kasun', 'Rajapaksha', 'Male', 'Kandy Road, Kurunegala', 'kasun@gmail.com', '0725678901', '1990-07-30'),
                                                                                                     ('Dilani', 'Jayasinghe', 'Female', 'Hospital Road, Jaffna', 'dilani@gmail.com', '0766789012', '1985-01-10'),
																									-- Patients
                                                                                                     ('Kamal', 'Gunaratne', 'Male', '1st Cross Street, Colombo', 'kamal@gmail.com', '0701112223', '1995-02-14'),
                                                                                                     ('Saman', 'Kumara', 'Male', 'High Level Road, Maharagama', 'saman@gmail.com', '0712223334', '1989-06-18'),
                                                                                                     ('Ruwan', 'Liyanage', 'Male', 'Lake Road, Anuradhapura', 'ruwan@gmail.com', '0723334445', '2000-09-05'),
                                                                                                     ('Mani', 'Somasundaram', 'Male', 'Main Street, Batticaloa', 'mani@gmail.com', '0754445556', '1978-12-01'),
                                                                                                     ('Fatima', 'Rizwan', 'Female', 'Mosque Road, Kalutara', 'fatima@gmail.com', '0765556667', '1992-04-22'),
                                                                                                     ('Nirosha', 'Devi', 'Female', 'Sea Street, Galle', 'nirosha@gmail.com', '0776667778', '1984-10-15'),
                                                                                                     ('Pradeep', 'Chandana', 'Male', 'By-pass Road, Ratnapura', 'pradeep@gmail.com', '0787778889', '1968-05-08'),
                                                                                                     ('Champa', 'Ranasinghe', 'Female', 'Green Lane, Gampaha', 'champa@gmail.com', '0718889990', '1973-01-30'),
                                                                                                     ('Dinesh', 'Priyantha', 'Male', 'New Road, Badulla', 'dinesh@gmail.com', '0729990001', '1998-11-11'),
                                                                                                     ('Sanduni', 'Fernando', 'Female', 'Beach Road, Panadura', 'sanduni@gmail.com', '0750001112', '2002-08-19'),
                                                                                                     ('Nuwan', 'Thushara', 'Male', 'Park Road, Nuwara Eliya', 'nuwan@gmail.com', '0761112223', '1981-03-03'),
                                                                                                     ('Gayani', 'Wickramasinghe', 'Female', 'Station Road, Kegalle', 'gayani@gmail.com', '0772223334', '1993-07-27'),
                                                                                                     ('Tharindu', 'Bandara', 'Male', 'Kandy Road, Matale', 'tharindu@gmail.com', '0783334445', '1987-12-14'),
                                                                                                     ('Ishara', 'Madushani', 'Female', 'Main Street, Hambantota', 'ishara@gmail.com', '0704445556', '1996-09-09');

-- Insert Departments 
INSERT INTO departments (name, location, description) VALUES
                                                          ('Cardiology', 'Building A - 2nd Floor', 'cardiovascular system management'),
                                                          ('Pediatrics', 'Building B - 1st Floor', 'children, and adolescents'),
                                                          ('General Medicine', 'Building A - Ground Floor', 'General adult healthcare and diagnosis'),
                                                          ('Orthopedics', 'Building C - 1st Floor', 'Musculoskeletal system disorders'),
                                                          ('Radiology', 'Building B - Ground Floor', 'Medical imaging and diagnostics');

-- Insert Doctors 
INSERT INTO doctors (id, department_id, specialization, qualification, consultation_fee) VALUES
                                                                                             (1, 1, 'Cardiologist', 'MBBS, MD ', 3500.00),
                                                                                             (2, 2, 'Pediatrician', 'MBBS, DCH', 2500.00),
                                                                                             (3, 3, 'General Physician', 'MBBS', 2000.00),
                                                                                             (4, 4, 'Orthopedic Surgeon', 'MBBS, MS ', 3000.00),
                                                                                             (5, 5, 'Radiologist', 'MBBS, MD ', 2800.00),
                                                                                             (6, 1, 'Interventional Cardiologist', 'MBBS, MD, FRCP', 4000.00);
>>>>>>> origin/rumesha-treatment-laboratory-and-billing-APIs

-- Update Department Head Doctors
UPDATE departments SET head_doctor_id = 1 WHERE id = 1;
UPDATE departments SET head_doctor_id = 2 WHERE id = 2;
UPDATE departments SET head_doctor_id = 3 WHERE id = 3;
UPDATE departments SET head_doctor_id = 4 WHERE id = 4;
UPDATE departments SET head_doctor_id = 5 WHERE id = 5;

-- Insert Patients
INSERT INTO patients (id, blood_group, emergency_contact) VALUES
                                                              (7, 'A+', '0775165454'),
                                                              (8, 'B+', '0725201542'),
                                                              (9, 'O+', '0727845153'),
                                                              (10, 'AB+', '0747845444'),
                                                              (11, 'O-', '0757884545'),
                                                              (12, 'A-', '0766461256'),
                                                              (13, 'B-', '0702545277'),
                                                              (14, 'O+', '0787856288'),
                                                              (15, 'AB-', '0702554999'),
                                                              (16, 'A+', '0752226600'),
                                                              (17, 'B+', '0712312312'),
                                                              (18, 'O+', '0723423423'),
                                                              (19, 'A+', '0774534534'),
                                                              (20, 'B-', '0745645645');

-- Insert Rooms
INSERT INTO rooms (room_number, bed_number, room_type, is_available, daily_rate) VALUES
                                                                                     ('R101', 'B1', 'ICU', FALSE, 15000.00),
                                                                                     ('R102', 'B2', 'ICU', TRUE, 15000.00),
                                                                                     ('R201', 'B1', 'Private Room', FALSE, 8000.00),
                                                                                     ('R202', 'B2', 'Private Room', TRUE, 8000.00),
                                                                                     ('R301', 'B1', 'General Ward', FALSE, 3000.00),
<<<<<<< HEAD
                                                                                     ('R302', 'B2', 'General Ward', TRUE, 3000.00);
=======
                                                                                     ('R301', 'B2', 'General Ward', TRUE, 3000.00);
>>>>>>> origin/rumesha-treatment-laboratory-and-billing-APIs

-- Insert Admissions
INSERT INTO admissions (patient_id, room_id, admit_date, discharge_date, status) VALUES
                                                                                     (7, 1, '2026-08-01 09:00:00', NULL, 'ADMITTED'),
                                                                                     (8, 3, '2026-08-15 10:30:00', '2026-08-10 12:00:00', 'DISCHARGED'),
                                                                                     (9, 5, '2026-08-12 14:00:00', NULL, 'ADMITTED');

<<<<<<< HEAD
-- insert appoiment
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, consultation_room, status) VALUES
																					(7, 1, '2026-08-10', '09:00:00', 'Room 101', 'COMPLETED'),
																					(7, 1, '2026-08-18', '10:00:00', 'Room 101', 'COMPLETED'),
																					(8, 2, '2026-08-11', '09:30:00', 'Room 102', 'COMPLETED'),
																					(9, 3, '2026-08-12', '10:00:00', 'Room 103', 'COMPLETED'),
																					(10, 4, '2026-08-13', '11:00:00', 'Room 104', 'COMPLETED'),
																					(11, 1, '2026-08-14', '09:00:00', 'Room 101', 'COMPLETED'),
																					(12, 1, '2026-08-15', '10:00:00', 'Room 101', 'COMPLETED'),
																					(13, 2, '2026-08-15', '11:00:00', 'Room 102', 'COMPLETED'),
																					(14, 3, '2026-08-16', '14:00:00', 'Room 103', 'COMPLETED'),
																					(15, 5, '2026-08-17', '15:00:00', 'Room 105', 'COMPLETED'),
																					(16, 1, '2026-08-27', '09:00:00', 'Room 101', 'BOOKED'),
																					(17, 2, '2026-08-27', '10:00:00', 'Room 102', 'BOOKED'),
																					(18, 3, '2026-08-26', '11:00:00', 'Room 103', 'BOOKED'),
																					(19, 4, '2026-08-26', '14:00:00', 'Room 104', 'BOOKED'),
																					(20, 6, '2026-08-25', '09:30:00', 'Room 106', 'BOOKED'),
																					(8, 2, '2026-08-27', '10:30:00', 'Room 102', 'BOOKED');
=======
-- Insert Appointments
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, consultation_room, status) VALUES
                                                                                                                    (7, 1, '2026-08-10', '09:00:00', 'Room 101', 'COMPLETED'),
                                                                                                                    -- multiple appoiment 
                                                                                                                    (7, 1, '2026-08-18', '10:00:00', 'Room 101', 'COMPLETED'), 
                                                                                                                    (8, 2, '2026-08-11', '09:30:00', 'Room 102', 'COMPLETED'),
                                                                                                                    (9, 3, '2026-08-12', '10:00:00', 'Room 103', 'COMPLETED'),
                                                                                                                    (10, 4, '2026-08-13', '11:00:00', 'Room 104', 'COMPLETED'),
                                                                                                                    (11, 1, '2026-08-14', '09:00:00', 'Room 101', 'COMPLETED'),
                                                                                                                    (12, 1, '2026-08-15', '10:00:00', 'Room 101', 'COMPLETED'),
                                                                                                                    (13, 2, '2026-08-15', '11:00:00', 'Room 102', 'COMPLETED'),
                                                                                                                    (14, 3, '2026-08-16', '14:00:00', 'Room 103', 'COMPLETED'),
                                                                                                                    (15, 5, '2026-08-17', '15:00:00', 'Room 105', 'COMPLETED'),
                                                                                                                    (16, 1, '2026-08-27', '09:00:00', 'Room 101', 'BOOKED'),
                                                                                                                    (17, 2, '2026-08-27', '10:00:00', 'Room 102', 'BOOKED'),
                                                                                                                    (18, 3, '2026-08-26', '11:00:00', 'Room 103', 'BOOKED'),
                                                                                                                    (19, 4, '2026-08-26', '14:00:00', 'Room 104', 'BOOKED'),
                                                                                                                    (20, 6, '2026-08-25', '09:30:00', 'Room 106', 'BOOKED'),
                                                                                                                    (8, 2, '2026-08-27', '10:30:00', 'Room 102', 'BOOKED');
>>>>>>> origin/rumesha-treatment-laboratory-and-billing-APIs

--  Insert Treatments
INSERT INTO treatments (appointment_id, patient_id, doctor_id, diagnosis, prescription, treatment_notes) VALUES
                                                                                                             (1, 7, 1, 'Hypertension', 'Amlodipine 5mg daily', 'Patient advised to reduce salt intake'),
                                                                                                             (3, 8, 2, 'Viral Fever', 'Paracetamol 500mg TDS', 'fluid intake recommended'),
                                                                                                             (4, 9, 3, 'Gastritis', 'Omeprazole 20mg BD', 'Avoid spicy food');

-- Insert Lab Tests
INSERT INTO lab_tests (patient_id, doctor_id, test_name, test_cost, test_date, result, technician_name, status) VALUES
                                                                                                                    (7, 1, 'ECG', 2500.00, '2026-08-10', 'Mild ST Elevation', 'Sadunika Malshi', 'COMPLETED'),
                                                                                                                    (7, 1, 'Lipid Profile', 3500.00, '2026-08-18', 'Cholesterol slightly high', 'Roshan Perera', 'COMPLETED'),
                                                                                                                    (8, 2, 'Full Blood Count', 1500.00, '2026-08-11', 'Normal WBC count', 'Navida Malkith', 'COMPLETED'),
                                                                                                                    (10, 4, 'X-Ray', 4000.00, '2026-08-13', 'No fractures detected', 'Naveen Theekshana', 'COMPLETED');

-- Insert Bills 
INSERT INTO bills (patient_id, bill_date, consultation_charge, room_charge, lab_charge, medicine_charge, total_amount, payment_status, payment_method) VALUES
<<<<<<< HEAD
																											   (7, '2026-08-10 11:00:00', 3500.00, 0.00, 2640.00, 1500.00, 7500.00, 'PAID', 'CARD'),
																											   (8, '2026-08-11 12:00:00', 2500.00, 40000.00, 1540.00, 2000.00, 46000.00, 'PAID', 'CASH'),
																											   (9, '2026-08-12 13:00:00', 2000.00, 0.00, 0.00, 1000.00, 3000.00, 'PAID', 'ONLINE'),
																											   (10, '2026-08-13 14:00:00', 3000.00, 0.00, 4540.00, 800.00, 7800.00, 'UNPAID', NULL),
																											   (11, '2026-08-14 11:30:00', 3500.00, 0.00, 0.00, 500.00, 4000.00, 'UNPAID', NULL),
																											   (12, '2026-08-15 12:30:00', 3500.00, 0.00, 0.00, 1200.00, 4700.00, 'PAID', 'CARD'),
																											   (13, '2026-08-15 13:30:00', 2500.00, 0.00, 0.00, 600.00, 3110.00, 'UNPAID', NULL),
																											   (14, '2026-08-16 15:00:00', 2000.00, 0.00, 0.00, 900.00, 2900.00, 'PAID', 'CASH'),
																											   (15, '2026-08-18 16:00:00', 2800.00, 0.00, 0.00, 1100.00, 3900.00, 'UNPAID', NULL),
																											   (7, '2026-08-19 12:00:00', 3500.00, 0.00, 3500.00, 2000.00, 9000.00, 'PAID', 'CARD'),
																											   (16, '2026-08-20 10:00:00', 3500.00, 0.00, 0.00, 0.00, 3500.00, 'UNPAID', NULL);
=======
                                                                                                                                                           (7, '2026-08-10 11:00:00', 3500.00, 0.00, 2640.00, 1500.00, 7500.00, 'PAID', 'CARD'),
                                                                                                                                                           (8, '2026-08-11 12:00:00', 2500.00, 40000.00, 1540.00, 2000.00, 46000.00, 'PAID', 'CASH'),
                                                                                                                                                           (9, '2026-08-12 13:00:00', 2000.00, 0.00, 0.00, 1000.00, 3000.00, 'PAID', 'ONLINE'),
                                                                                                                                                           (10, '2026-08-13 14:00:00', 3000.00, 0.00, 4540.00, 800.00, 7800.00, 'UNPAID', NULL),
                                                                                                                                                           (11, '2026-08-14 11:30:00', 3500.00, 0.00, 0.00, 500.00, 4000.00, 'UNPAID', NULL),
                                                                                                                                                           (12, '2026-08-15 12:30:00', 3500.00, 0.00, 0.00, 1200.00, 4700.00, 'PAID', 'CARD'),
                                                                                                                                                           (13, '2026-08-15 13:30:00', 2500.00, 0.00, 0.00, 600.00, 3110.00, 'UNPAID', NULL),
                                                                                                                                                           (14, '2026-08-16 15:00:00', 2000.00, 0.00, 0.00, 900.00, 2900.00, 'PAID', 'CASH'),
                                                                                                                                                           (15, '2026-08-18 16:00:00', 2800.00, 0.00, 0.00, 1100.00, 3900.00, 'UNPAID', NULL),
                                                                                                                                                           (7, '2026-08-19 12:00:00', 3500.00, 0.00, 3500.00, 2000.00, 9000.00, 'PAID', 'CARD'),
                                                                                                                                                           (16, '2026-08-20 10:00:00', 3500.00, 0.00, 0.00, 0.00, 3500.00, 'UNPAID', NULL);
>>>>>>> origin/rumesha-treatment-laboratory-and-billing-APIs

-- TASK 06: SQL QUERIES


-- Display all patient details
SELECT p.id AS patient_id, CONCAT(per.first_name, ' ', per.last_name) AS full_name,
       per.gender, per.date_of_birth, per.phone_number, per.address,
       p.blood_group, p.emergency_contact
FROM patients p
         JOIN persons per ON p.id = per.id;

-- List doctors by department
SELECT d.id AS doctor_id, CONCAT(per.first_name, ' ', per.last_name) AS doctor_name,
       d.specialization, dept.name AS department_name, dept.location
FROM doctors d
         JOIN persons per ON d.id = per.id
         LEFT JOIN departments dept ON d.department_id = dept.id
ORDER BY dept.name;

--  Display appointments scheduled for a specific doctor
SELECT a.id AS appointment_id, CONCAT(per.first_name, ' ', per.last_name) AS patient_name,
       a.appointment_date, a.appointment_time, a.consultation_room, a.status
FROM appointments a
         JOIN patients p ON a.patient_id = p.id
         JOIN persons per ON p.id = per.id
WHERE a.doctor_id = 1;

-- Find patients admitted to ICU rooms
SELECT adm.id AS admission_id, CONCAT(per.first_name, ' ', per.last_name) AS patient_name,
       r.room_number, r.room_type, adm.admit_date, adm.status
FROM admissions adm
         JOIN patients p ON adm.patient_id = p.id
         JOIN persons per ON p.id = per.id
         JOIN rooms r ON adm.room_id = r.id
WHERE r.room_type = 'ICU' AND adm.status = 'ADMITTED';

--  Display unpaid bills
SELECT b.id AS bill_id, CONCAT(per.first_name, ' ', per.last_name) AS patient_name,
       b.bill_date, b.total_amount, b.payment_status
FROM bills b
         JOIN patients p ON b.patient_id = p.id
         JOIN persons per ON p.id = per.id
WHERE b.payment_status = 'UNPAID';

-- Calculate total revenue generated by the hospital (from PAID bills)
SELECT SUM(total_amount) AS total_revenue
FROM bills
WHERE payment_status = 'PAID';

--  Find the most frequently visited doctor
SELECT d.id AS doctor_id, CONCAT(per.first_name, ' ', per.last_name) AS doctor_name,
       COUNT(a.id) AS total_appointments
FROM doctors d
         JOIN persons per ON d.id = per.id
         JOIN appointments a ON d.id = a.doctor_id
GROUP BY d.id, doctor_name
ORDER BY total_appointments DESC
    LIMIT 1;

-- Display patients with multiple appointments
SELECT p.id AS patient_id, CONCAT(per.first_name, ' ', per.last_name) AS patient_name,
       COUNT(a.id) AS appointment_count
FROM patients p
         JOIN persons per ON p.id = per.id
         JOIN appointments a ON p.id = a.patient_id
GROUP BY p.id, patient_name
HAVING COUNT(a.id) > 1;

-- List laboratory tests completed within a given date range
SELECT lt.id AS test_id, CONCAT(per.first_name, ' ', per.last_name) AS patient_name,
       lt.test_name, lt.test_date, lt.result, lt.status
FROM lab_tests lt
         JOIN patients p ON lt.patient_id = p.id
         JOIN persons per ON p.id = per.id
WHERE lt.status = 'COMPLETED'
  AND lt.test_date BETWEEN '2026-08-01' AND '2026-08-31';

-- Display room availability
SELECT room_number, bed_number, room_type, daily_rate,
       CASE WHEN is_available = TRUE THEN 'Available' ELSE 'Occupied' END AS availability_status
FROM rooms;


-- TASK 07: VIEWS

--  Unpaid Bills Details View
CREATE OR REPLACE VIEW vw_unpaid_bills AS
SELECT
    b.id AS bill_id,
    CONCAT(p_person.first_name, ' ', p_person.last_name) AS patient_name,
    p_person.phone_number,
    b.bill_date,
    b.total_amount,
    b.payment_status
FROM bills b
         JOIN patients p ON b.patient_id = p.id
         JOIN persons p_person ON p.id = p_person.id
WHERE b.payment_status = 'UNPAID';

-- Room Availability Status View
CREATE OR REPLACE VIEW vw_room_availability AS
SELECT
    id AS room_id,
    room_number,
    bed_number,
    room_type,
    daily_rate,
    CASE
        WHEN is_available = TRUE THEN 'Available'
        ELSE 'Occupied'
        END AS status
FROM rooms;


-- TASK 08: STORED PROCEDURES

DELIMITER //

-- Schedule a New Appointment
CREATE PROCEDURE sp_book_appointment(
    IN p_patient_id BIGINT,
    IN p_doctor_id BIGINT,
    IN p_app_date DATE,
    IN p_app_time TIME,
    IN p_room VARCHAR(20)
)
BEGIN
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, consultation_room, status)
VALUES (p_patient_id, p_doctor_id, p_app_date, p_app_time, p_room, 'BOOKED');
END //

-- Discharge Patient and Update Room Availability
CREATE PROCEDURE sp_discharge_patient(
    IN p_admission_id BIGINT
)
BEGIN
    DECLARE v_room_id BIGINT;

    -- Get Room ID for the admission
SELECT room_id INTO v_room_id
FROM admissions
WHERE id = p_admission_id;

-- Update Admission Status & Discharge Date
UPDATE admissions
SET status = 'DISCHARGED', discharge_date = NOW()
WHERE id = p_admission_id;

-- Set Room back to Available
UPDATE rooms
SET is_available = TRUE
WHERE id = v_room_id;
END //

DELIMITER ;

-- TASK 09: USER-DEFINED FUNCTIONS

DELIMITER //

-- Calculate Total Revenue from a Specific Patient
CREATE FUNCTION fn_get_patient_total_payments(p_patient_id BIGINT)
    RETURNS DECIMAL(10,2)
    DETERMINISTIC
    READS SQL DATA
BEGIN
    DECLARE v_total DECIMAL(10,2);

SELECT COALESCE(SUM(total_amount), 0.00) INTO v_total
FROM bills
WHERE patient_id = p_patient_id AND payment_status = 'PAID';

RETURN v_total;
END //

-- Get Total Appointment Count for a Doctor
CREATE FUNCTION fn_get_doctor_appointment_count(p_doctor_id BIGINT)
    RETURNS INT
    DETERMINISTIC
    READS SQL DATA
BEGIN
    DECLARE v_count INT;

SELECT COUNT(*) INTO v_count
FROM appointments
WHERE doctor_id = p_doctor_id;

RETURN v_count;
END //

DELIMITER ;


-- TASK 10: TRIGGERS

DELIMITER //

-- Automatically Mark Room as Occupied when Admitted
CREATE TRIGGER trg_after_patient_admission
    AFTER INSERT ON admissions
    FOR EACH ROW
BEGIN
    IF NEW.status = 'ADMITTED' THEN
    UPDATE rooms
    SET is_available = FALSE
    WHERE id = NEW.room_id;
END IF;
END //

-- Prevent Appointment Booking Clash (Doctor, Date, Time)
CREATE TRIGGER trg_prevent_appointment_clash
    BEFORE INSERT ON appointments
    FOR EACH ROW
BEGIN
    DECLARE v_clash_count INT;
    SELECT COUNT(*) INTO v_clash_count
    FROM appointments
    WHERE doctor_id = NEW.doctor_id
      AND appointment_date = NEW.appointment_date
      AND appointment_time = NEW.appointment_time
      AND status != 'CANCELLED';

    IF v_clash_count > 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Error:doctor already the selected  has appointment at this date and time.';
END IF;
END //

DELIMITER ;

