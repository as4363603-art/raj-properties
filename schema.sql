CREATE DATABASE IF NOT EXISTS real_estate_db;
USE real_estate_db;

-- Table: admin
CREATE TABLE IF NOT EXISTS admin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

-- Table: agents
CREATE TABLE IF NOT EXISTS agents (
    agent_id INT AUTO_INCREMENT PRIMARY KEY,
    agent_name VARCHAR(100) NOT NULL,
    contact VARCHAR(20) NOT NULL
);

-- Table: buyers
CREATE TABLE IF NOT EXISTS buyers (
    buyer_id INT AUTO_INCREMENT PRIMARY KEY,
    buyer_name VARCHAR(100) NOT NULL,
    contact VARCHAR(20) NOT NULL
);

-- Table: plots
CREATE TABLE IF NOT EXISTS plots (
    plot_id VARCHAR(50) PRIMARY KEY,
    plot_size VARCHAR(50),
    location VARCHAR(255),
    buyer_name VARCHAR(100),
    agent_name VARCHAR(100),
    price DECIMAL(15, 2),
    status ENUM('Sell', 'Sold Out', 'Available') DEFAULT 'Available',
    date DATE
);

-- Initial Admin Data
INSERT INTO admin (username, password) VALUES ('admin', 'admin123');

-- Sample Data (Optional)
INSERT INTO agents (agent_name, contact) VALUES ('John Doe', '1234567890');
INSERT INTO buyers (buyer_name, contact) VALUES ('Alice Smith', '0987654321');
