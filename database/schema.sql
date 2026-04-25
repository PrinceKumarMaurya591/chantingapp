-- Chanting App Database Schema
-- MySQL 8.0+

CREATE DATABASE IF NOT EXISTS chanting_app
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE chanting_app;

-- Users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    display_name VARCHAR(100),
    profile_image_url VARCHAR(500),
    role ENUM('USER', 'ADMIN') NOT NULL DEFAULT 'USER',
    email_verified BOOLEAN NOT NULL DEFAULT FALSE,
    total_chants_count BIGINT NOT NULL DEFAULT 0,
    current_streak INT NOT NULL DEFAULT 0,
    longest_streak INT NOT NULL DEFAULT 0,
    last_chant_date DATETIME,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_users_username (username),
    INDEX idx_users_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Chants table
CREATE TABLE IF NOT EXISTS chants (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    chant_name VARCHAR(100) NOT NULL,
    target_count INT NOT NULL,
    completed_count INT NOT NULL DEFAULT 0,
    duration_seconds BIGINT,
    notes VARCHAR(500),
    chant_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_completed BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_chants_user_id (user_id),
    INDEX idx_chants_chant_date (chant_date),
    INDEX idx_chants_user_date (user_id, chant_date),
    INDEX idx_chants_user_name (user_id, chant_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Chant presets table
CREATE TABLE IF NOT EXISTS chant_presets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    preset_name VARCHAR(100) NOT NULL,
    chant_name VARCHAR(100) NOT NULL,
    target_count INT NOT NULL,
    is_default BOOLEAN NOT NULL DEFAULT FALSE,
    sort_order INT NOT NULL DEFAULT 0,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_presets_user_id (user_id),
    INDEX idx_presets_user_order (user_id, sort_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert default presets for new users (handled by application)
-- This is a sample data for testing
INSERT INTO chant_presets (user_id, preset_name, chant_name, target_count, is_default, sort_order)
SELECT 
    u.id, 'Ram Ram', 'Ram Ram', 108, TRUE, 1
FROM users u
WHERE NOT EXISTS (SELECT 1 FROM chant_presets cp WHERE cp.user_id = u.id AND cp.is_default = TRUE);
