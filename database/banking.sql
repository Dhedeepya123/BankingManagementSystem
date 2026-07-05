-- Create Database
CREATE DATABASE IF NOT EXISTS banking_management;

USE banking_management;

-- ===========================
-- Customer Table
-- ===========================
CREATE TABLE customer (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15) UNIQUE NOT NULL,
    address VARCHAR(255) NOT NULL
);

-- ===========================
-- Account Table
-- ===========================
CREATE TABLE account (
    account_number BIGINT PRIMARY KEY,
    customer_id INT NOT NULL,
    account_type VARCHAR(20) NOT NULL,
    balance DOUBLE NOT NULL DEFAULT 0,

    CONSTRAINT fk_customer
    FOREIGN KEY(customer_id)
    REFERENCES customer(customer_id)
    ON DELETE CASCADE
);

-- ===========================
-- Transaction Table
-- ===========================
CREATE TABLE transaction_history (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    account_number BIGINT NOT NULL,
    transaction_type VARCHAR(20) NOT NULL,
    amount DOUBLE NOT NULL,
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_account
    FOREIGN KEY(account_number)
    REFERENCES account(account_number)
    ON DELETE CASCADE
);