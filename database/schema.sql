CREATE DATABASE IF NOT EXISTS ckc_db;
USE ckc_db;

DROP TABLE IF EXISTS ledger_transactions;
DROP TABLE IF EXISTS usage_sessions;
DROP TABLE IF EXISTS work_orders;
DROP TABLE IF EXISTS consumables;
DROP TABLE IF EXISTS equipment;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('USER', 'TRAINER', 'KITCHEN_TECH') NOT NULL DEFAULT 'USER',
    credit_balance DECIMAL(10, 2) NOT NULL DEFAULT 50.00
);

CREATE TABLE equipment (
    equipment_id INT AUTO_INCREMENT PRIMARY KEY,
    asset_tag VARCHAR(50) NOT NULL UNIQUE,
    make VARCHAR(80) NOT NULL,
    model VARCHAR(80) NOT NULL,
    category VARCHAR(60) NOT NULL,
    hourly_credit_rate DECIMAL(10, 2) NOT NULL,
    status ENUM('AVAILABLE', 'IN_USE', 'MAINTENANCE') NOT NULL DEFAULT 'AVAILABLE',
    wear_hours DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    service_threshold_hours DECIMAL(10, 2) NOT NULL DEFAULT 100.00
);

CREATE TABLE consumables (
    consumable_id INT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(100) NOT NULL,
    unit VARCHAR(30) NOT NULL,
    current_stock DECIMAL(10, 2) NOT NULL,
    daily_consumption_rate DECIMAL(10, 2) NOT NULL DEFAULT 2.50,
    min_threshold DECIMAL(10, 2) NOT NULL DEFAULT 10.00,
    credit_rate_per_unit DECIMAL(10, 2) NOT NULL
);

CREATE TABLE usage_sessions (
    session_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    equipment_id INT NOT NULL,
    check_in_time DATETIME NOT NULL,
    check_out_time DATETIME NULL,
    elapsed_hours DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    consumable_used VARCHAR(100) NULL,
    consumable_qty DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    total_debit DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    status ENUM('ACTIVE', 'COMPLETED') NOT NULL DEFAULT 'ACTIVE',
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (equipment_id) REFERENCES equipment(equipment_id)
);

CREATE TABLE work_orders (
    work_order_id INT AUTO_INCREMENT PRIMARY KEY,
    order_type ENUM('MAINTENANCE', 'MEMBER_PREP', 'EXTERNAL_CLIENT') NOT NULL,
    title VARCHAR(150) NOT NULL,
    equipment_id INT NULL,
    assigned_to INT NULL,
    priority ENUM('LOW', 'MEDIUM', 'HIGH') NOT NULL DEFAULT 'MEDIUM',
    status ENUM('OPEN', 'COMPLETED') NOT NULL DEFAULT 'OPEN',
    credit_reward DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (equipment_id) REFERENCES equipment(equipment_id),
    FOREIGN KEY (assigned_to) REFERENCES users(user_id)
);

CREATE TABLE ledger_transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    type ENUM('CREDIT', 'DEBIT') NOT NULL,
    activity_category ENUM('SESSION_USAGE', 'DONATION', 'TRAINING', 'MAINTENANCE', 'WORK_ORDER') NOT NULL,
    description VARCHAR(200) NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    billing_month VARCHAR(7) NOT NULL,
    settled BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Sample Demo Users (Password for all: pass123)
INSERT INTO users (name, email, password_hash, role, credit_balance) VALUES
('Mahmoud Salem', 'mahmoud@ckc.ca', 'pass123', 'USER', 120.00),
('Avin Malik', 'avin@ckc.ca', 'pass123', 'TRAINER', 210.00),
('Dhruv Malan', 'dhruv@ckc.ca', 'pass123', 'KITCHEN_TECH', 300.00),
('Michael Muliro', 'michael@ckc.ca', 'pass123', 'USER', 85.00);

-- Sample Kitchen Equipment
INSERT INTO equipment (asset_tag, make, model, category, hourly_credit_rate, status, wear_hours, service_threshold_hours) VALUES
('CKC-OVN-01', 'Vulcan', 'VC4GD Convection', 'Commercial Oven', 15.00, 'AVAILABLE', 94.00, 100.00),
('CKC-MIX-02', 'Hobart', 'HL600 Legacy', 'Stand Mixer', 10.00, 'AVAILABLE', 42.50, 100.00),
('CKC-CLR-03', 'True', 'T-49F Freezer', 'Walk-In Cooler', 8.00, 'AVAILABLE', 110.00, 120.00);

-- Sample Consumables & Ingredients
INSERT INTO consumables (item_name, unit, current_stock, daily_consumption_rate, min_threshold, credit_rate_per_unit) VALUES
('Organic Bread Flour', 'kg', 12.00, 4.00, 15.00, 2.50),
('Eco Takeout Boxes', 'packs', 45.00, 5.00, 20.00, 3.00),
('Extra Virgin Olive Oil', 'liters', 8.00, 2.00, 10.00, 4.50);

-- Sample Work Orders & Maintenance Tasks
INSERT INTO work_orders (order_type, title, equipment_id, assigned_to, priority, status, credit_reward) VALUES
('MAINTENANCE', 'Inspect & calibrate Vulcan Oven heating element', 1, 3, 'HIGH', 'OPEN', 35.00),
('EXTERNAL_CLIENT', 'Catering Prep: 150 Artisan Sourdough Loaves', 1, 3, 'HIGH', 'OPEN', 60.00),
('MEMBER_PREP', 'Batch dough prep for weekend co-op bake', 2, NULL, 'MEDIUM', 'OPEN', 25.00);

-- Sample Ledger Transactions
INSERT INTO ledger_transactions (user_id, type, activity_category, description, amount, billing_month, settled) VALUES
(1, 'DEBIT', 'SESSION_USAGE', 'Convection Oven (2 hrs) + 5kg Flour', 42.50, '2026-12', FALSE),
(2, 'CREDIT', 'TRAINING', 'Food-Safety & Stand Mixer Certification', 40.00, '2026-12', TRUE),
(3, 'CREDIT', 'MAINTENANCE', 'Descaled steam station & calibrated scales', 35.00, '2026-12', TRUE);
