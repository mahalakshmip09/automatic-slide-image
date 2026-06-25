-- ============================================
-- Jaisrie Marketing — Database Setup
-- Run this in MySQL Workbench / phpMyAdmin / CLI
-- ============================================

-- 1. Create the database
CREATE DATABASE IF NOT EXISTS jaisrie_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE jaisrie_db;

-- 2. Create the customers table
-- (Spring Boot/Hibernate will also auto-create this if ddl-auto=update,
--  but run this manually if you prefer full control over the schema)
CREATE TABLE IF NOT EXISTS customers (
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    name              VARCHAR(100)  NOT NULL,
    mobile_number     VARCHAR(15)   NOT NULL,
    email             VARCHAR(100),
    service_required  VARCHAR(50),
    message           TEXT,
    created_at        DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_mobile (mobile_number),
    INDEX idx_service (service_required),
    INDEX idx_created (created_at)
) ENGINE=InnoDB;

-- 3. (Optional) Create a dedicated DB user instead of using root in production
CREATE USER IF NOT EXISTS 'jaisrie_user'@'localhost' IDENTIFIED BY 'StrongPassword123!';
GRANT ALL PRIVILEGES ON jaisrie_db.* TO 'jaisrie_user'@'localhost';
FLUSH PRIVILEGES;

-- ============================================
-- Sample queries for your admin reference
-- ============================================

-- View all customer enquiries, newest first
-- SELECT * FROM customers ORDER BY created_at DESC;

-- Count enquiries by service type
-- SELECT service_required, COUNT(*) AS total
-- FROM customers
-- GROUP BY service_required;

-- Find enquiries from today
-- SELECT * FROM customers WHERE DATE(created_at) = CURDATE();

-- Search by mobile number
-- SELECT * FROM customers WHERE mobile_number = '9876543210';
