-- ============================================
-- Jaisrie Marketing — PostgreSQL schema (for Render)
-- You usually DON'T need to run this manually —
-- Hibernate creates the table automatically on first run
-- because spring.jpa.hibernate.ddl-auto=update
--
-- Only run this yourself if you want full manual control.
-- Paste it into Render's "Connect -> psql" shell, or any
-- Postgres client (DBeaver, pgAdmin, TablePlus).
-- ============================================

CREATE TABLE IF NOT EXISTS customers (
    id                BIGSERIAL PRIMARY KEY,
    name              VARCHAR(100)  NOT NULL,
    mobile_number     VARCHAR(15)   NOT NULL,
    email             VARCHAR(100),
    service_required  VARCHAR(50),
    message           TEXT,
    created_at        TIMESTAMP     NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_mobile  ON customers (mobile_number);
CREATE INDEX IF NOT EXISTS idx_service ON customers (service_required);
CREATE INDEX IF NOT EXISTS idx_created ON customers (created_at);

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
-- SELECT * FROM customers WHERE created_at::date = CURRENT_DATE;

-- Search by mobile number
-- SELECT * FROM customers WHERE mobile_number = '9876543210';
