CREATE DATABASE IF NOT EXISTS nexus;

USE nexus;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) NOT NULL PRIMARY KEY,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100),
    role VARCHAR(50),
    email VARCHAR(100) UNIQUE
);

-- Categories Table
CREATE TABLE IF NOT EXISTS categories (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500),
    image_url VARCHAR(500),
    is_active BOOLEAN,
    created_at DATETIME,
    updated_at DATETIME
);