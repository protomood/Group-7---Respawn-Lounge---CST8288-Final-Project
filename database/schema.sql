CREATE DATABASE IF NOT EXISTS respawn_lounge;
USE respawn_lounge;

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL,
    role ENUM('PLAYER', 'COACH', 'LOUNGE_TECH') NOT NULL,
    credit_balance DECIMAL(10,2) DEFAULT 50.00
);

CREATE TABLE gaming_stations (
    station_id INT AUTO_INCREMENT PRIMARY KEY,
    station_name VARCHAR(50) NOT NULL,
    platform_type VARCHAR(30) NOT NULL,
    hourly_credit_cost DECIMAL(10,2) NOT NULL,
    status ENUM('AVAILABLE', 'IN_USE', 'MAINTENANCE') DEFAULT 'AVAILABLE',
    hours_since_service INT DEFAULT 0
);

CREATE TABLE peripherals (
    peripheral_id INT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(60) NOT NULL,
    category VARCHAR(30) NOT NULL,
    quantity_available INT NOT NULL,
    min_threshold INT DEFAULT 3,
    credit_cost DECIMAL(10,2) NOT NULL
);

CREATE TABLE bookings (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    station_id INT NOT NULL,
    start_time DATETIME NOT NULL,
    duration_hours INT NOT NULL,
    total_credits_debited DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (station_id) REFERENCES gaming_stations(station_id)
);

CREATE TABLE maintenance_tickets (
    ticket_id INT AUTO_INCREMENT PRIMARY KEY,
    station_id INT NOT NULL,
    assigned_tech_id INT,
    issue_description TEXT NOT NULL,
    status ENUM('OPEN', 'COMPLETED') DEFAULT 'OPEN',
    credit_reward DECIMAL(10,2) DEFAULT 25.00,
    FOREIGN KEY (station_id) REFERENCES gaming_stations(station_id),
    FOREIGN KEY (assigned_tech_id) REFERENCES users(user_id)
);

CREATE TABLE ledger_transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    transaction_type ENUM('CREDIT', 'DEBIT') NOT NULL,
    category ENUM('BOOKING', 'DONATION', 'COACHING', 'MAINTENANCE') NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Sample Seed Data
INSERT INTO users (username, password_hash, email, role, credit_balance) VALUES
('player1', 'pass123', 'player1@respawn.ca', 'PLAYER', 100.00),
('coach1', 'pass123', 'coach1@respawn.ca', 'COACH', 150.00),
('tech1', 'pass123', 'tech1@respawn.ca', 'LOUNGE_TECH', 200.00);

INSERT INTO gaming_stations (station_name, platform_type, hourly_credit_cost, status, hours_since_service) VALUES
('Rig-Alpha-01', 'PC RTX 4090', 15.00, 'AVAILABLE', 12),
('Console-Zone-02', 'PS5 Pro', 10.00, 'AVAILABLE', 48);

INSERT INTO peripherals (item_name, category, quantity_available, min_threshold, credit_cost) VALUES
('HyperX Cloud III', 'Headset', 5, 2, 5.00),
('DualSense Edge', 'Controller', 2, 3, 5.00);
