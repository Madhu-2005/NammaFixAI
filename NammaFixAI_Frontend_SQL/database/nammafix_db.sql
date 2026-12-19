-- NammaFix AI database schema (MySQL 8+)
-- Run this script in MySQL Workbench.
CREATE DATABASE IF NOT EXISTS nammafix_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE nammafix_db;

CREATE TABLE IF NOT EXISTS users (
  user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  full_name VARCHAR(120) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  phone VARCHAR(15) UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  role ENUM('CITIZEN','OFFICER','ADMIN') NOT NULL DEFAULT 'CITIZEN',
  account_status ENUM('ACTIVE','INACTIVE','BLOCKED') NOT NULL DEFAULT 'ACTIVE',
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS departments (
  department_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  department_name VARCHAR(120) NOT NULL UNIQUE,
  description VARCHAR(500),
  contact_email VARCHAR(150),
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS officers (
  officer_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL UNIQUE,
  department_id BIGINT NOT NULL,
  designation VARCHAR(100),
  is_available BOOLEAN NOT NULL DEFAULT TRUE,
  CONSTRAINT fk_officer_user FOREIGN KEY (user_id) REFERENCES users(user_id),
  CONSTRAINT fk_officer_department FOREIGN KEY (department_id) REFERENCES departments(department_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS complaints (
  complaint_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  reference_code VARCHAR(30) NOT NULL UNIQUE,
  citizen_id BIGINT NOT NULL,
  department_id BIGINT NULL,
  category ENUM('ROAD_POTHOLE','WASTE','WATER','STREET_LIGHT','DRAINAGE','OTHER') NOT NULL,
  title VARCHAR(160) NOT NULL,
  description TEXT NOT NULL,
  address VARCHAR(500) NOT NULL,
  area VARCHAR(120) NOT NULL,
  latitude DECIMAL(10,7) NULL,
  longitude DECIMAL(10,7) NULL,
  priority ENUM('LOW','NORMAL','HIGH','URGENT') NOT NULL DEFAULT 'NORMAL',
  status ENUM('SUBMITTED','UNDER_REVIEW','ASSIGNED','IN_PROGRESS','RESOLVED','REOPENED','REJECTED') NOT NULL DEFAULT 'SUBMITTED',
  duplicate_of BIGINT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  resolved_at TIMESTAMP NULL,
  CONSTRAINT fk_complaint_citizen FOREIGN KEY (citizen_id) REFERENCES users(user_id),
  CONSTRAINT fk_complaint_department FOREIGN KEY (department_id) REFERENCES departments(department_id),
  CONSTRAINT fk_complaint_duplicate FOREIGN KEY (duplicate_of) REFERENCES complaints(complaint_id),
  INDEX idx_complaint_status (status),
  INDEX idx_complaint_category (category),
  INDEX idx_complaint_area (area),
  INDEX idx_complaint_created (created_at)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS complaint_assignments (
  assignment_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  complaint_id BIGINT NOT NULL,
  officer_id BIGINT NOT NULL,
  assigned_by BIGINT NOT NULL,
  assigned_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  remarks VARCHAR(500),
  CONSTRAINT fk_assignment_complaint FOREIGN KEY (complaint_id) REFERENCES complaints(complaint_id),
  CONSTRAINT fk_assignment_officer FOREIGN KEY (officer_id) REFERENCES officers(officer_id),
  CONSTRAINT fk_assignment_admin FOREIGN KEY (assigned_by) REFERENCES users(user_id),
  INDEX idx_assignment_complaint (complaint_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS complaint_images (
  image_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  complaint_id BIGINT NOT NULL,
  image_url VARCHAR(1000) NOT NULL,
  image_type ENUM('CITIZEN_EVIDENCE','RESOLUTION_EVIDENCE') NOT NULL DEFAULT 'CITIZEN_EVIDENCE',
  uploaded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_image_complaint FOREIGN KEY (complaint_id) REFERENCES complaints(complaint_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS complaint_status_history (
  history_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  complaint_id BIGINT NOT NULL,
  changed_by BIGINT NULL,
  old_status VARCHAR(30),
  new_status VARCHAR(30) NOT NULL,
  remarks VARCHAR(1000),
  changed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_history_complaint FOREIGN KEY (complaint_id) REFERENCES complaints(complaint_id),
  CONSTRAINT fk_history_user FOREIGN KEY (changed_by) REFERENCES users(user_id),
  INDEX idx_history_complaint (complaint_id, changed_at)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS ai_analysis (
  analysis_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  complaint_id BIGINT NOT NULL,
  predicted_category VARCHAR(60),
  suggested_priority ENUM('LOW','NORMAL','HIGH','URGENT') NULL,
  confidence_score DECIMAL(5,4) NULL,
  duplicate_group VARCHAR(100),
  summary TEXT,
  model_name VARCHAR(120),
  human_reviewed BOOLEAN NOT NULL DEFAULT FALSE,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_ai_complaint FOREIGN KEY (complaint_id) REFERENCES complaints(complaint_id),
  INDEX idx_ai_duplicate_group (duplicate_group)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS complaint_feedback (
  feedback_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  complaint_id BIGINT NOT NULL,
  citizen_id BIGINT NOT NULL,
  rating TINYINT NOT NULL,
  comments VARCHAR(1000),
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT chk_feedback_rating CHECK (rating BETWEEN 1 AND 5),
  CONSTRAINT fk_feedback_complaint FOREIGN KEY (complaint_id) REFERENCES complaints(complaint_id),
  CONSTRAINT fk_feedback_user FOREIGN KEY (citizen_id) REFERENCES users(user_id),
  UNIQUE KEY uq_feedback_complaint_citizen (complaint_id, citizen_id)
) ENGINE=InnoDB;

-- Starter departments
INSERT IGNORE INTO departments (department_name, description) VALUES
('Road Maintenance','Road damage and pothole maintenance'),
('Sanitation','Garbage collection and public cleanliness'),
('Water Supply','Water leakage and public water supply'),
('Street Lighting','Public street light maintenance'),
('Drainage','Drainage and sewage related issues'),
('General Civic Services','Other civic complaints');

-- Check created tables
SHOW TABLES;
