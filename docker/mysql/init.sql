CREATE DATABASE IF NOT EXISTS `whale_cms` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `whale_cms`;

-- User table
CREATE TABLE IF NOT EXISTS `t_user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `username` VARCHAR(64) NOT NULL,
    `password_hash` VARCHAR(255) NOT NULL,
    `role` VARCHAR(32) NOT NULL COMMENT 'COORDINATOR / CUSTOMER',
    `customer_code` VARCHAR(64) DEFAULT NULL,
    `email` VARCHAR(128) DEFAULT NULL,
    `phone` VARCHAR(32) DEFAULT NULL,
    `is_deleted` TINYINT NOT NULL DEFAULT 0,
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Container table
CREATE TABLE IF NOT EXISTS `t_container` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `container_no` VARCHAR(32) NOT NULL,
    `customer_code` VARCHAR(64) NOT NULL,
    `current_status` VARCHAR(64) NOT NULL DEFAULT 'NEWLY_REGISTERED',
    `shipping_line` VARCHAR(128) DEFAULT NULL,
    `vessel_name` VARCHAR(128) DEFAULT NULL,
    `eta` DATE DEFAULT NULL,
    `free_days` INT DEFAULT NULL,
    `detention_start_date` DATE DEFAULT NULL,
    `delivery_date` DATE DEFAULT NULL,
    `is_deleted` TINYINT NOT NULL DEFAULT 0,
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    INDEX `idx_container_no` (`container_no`),
    INDEX `idx_customer_code` (`customer_code`),
    INDEX `idx_current_status` (`current_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Container event table
CREATE TABLE IF NOT EXISTS `t_container_event` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `container_id` BIGINT NOT NULL,
    `event_type` VARCHAR(64) NOT NULL,
    `event_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `description` TEXT DEFAULT NULL,
    `operator_id` BIGINT DEFAULT NULL,
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    INDEX `idx_container_id` (`container_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Notification table
CREATE TABLE IF NOT EXISTS `t_notification` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `container_id` BIGINT DEFAULT NULL,
    `recipient_id` BIGINT NOT NULL,
    `type` VARCHAR(64) NOT NULL,
    `channel` VARCHAR(32) NOT NULL COMMENT 'EMAIL / PORTAL',
    `title` VARCHAR(255) DEFAULT NULL,
    `content` TEXT DEFAULT NULL,
    `status` VARCHAR(32) NOT NULL DEFAULT 'PENDING',
    `sent_at` DATETIME DEFAULT NULL,
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    INDEX `idx_recipient_id` (`recipient_id`),
    INDEX `idx_container_id` (`container_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Delivery schedule table
CREATE TABLE IF NOT EXISTS `t_delivery_schedule` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `container_id` BIGINT NOT NULL,
    `requested_date` DATE DEFAULT NULL,
    `provider_response` VARCHAR(32) DEFAULT NULL COMMENT 'POSSIBLE / NOT_POSSIBLE',
    `customer_preference` VARCHAR(32) DEFAULT NULL COMMENT 'SELECTED / SCHEDULE_FOR_ME',
    `status` VARCHAR(32) NOT NULL DEFAULT 'PENDING' COMMENT 'PENDING / PENCILLED / CONFIRMED / REJECTED',
    `confirmed_at` DATETIME DEFAULT NULL,
    `is_deleted` TINYINT NOT NULL DEFAULT 0,
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    INDEX `idx_container_id` (`container_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Site profile table
CREATE TABLE IF NOT EXISTS `t_site_profile` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `customer_code` VARCHAR(64) NOT NULL,
    `opening_hours` VARCHAR(128) DEFAULT NULL,
    `capacity` INT DEFAULT NULL,
    `address` VARCHAR(512) DEFAULT NULL,
    `contact_info` VARCHAR(255) DEFAULT NULL,
    `is_deleted` TINYINT NOT NULL DEFAULT 0,
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    INDEX `idx_customer_code` (`customer_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Audit log table
CREATE TABLE IF NOT EXISTS `t_audit_log` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `user_id` BIGINT DEFAULT NULL,
    `action` VARCHAR(128) NOT NULL,
    `target_type` VARCHAR(64) DEFAULT NULL,
    `target_id` BIGINT DEFAULT NULL,
    `detail` JSON DEFAULT NULL,
    `ip_address` VARCHAR(64) DEFAULT NULL,
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Seed default admin user (password: admin123)
INSERT INTO `t_user` (`username`, `password_hash`, `role`, `email`)
VALUES ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'COORDINATOR', 'admin@whale.com');
