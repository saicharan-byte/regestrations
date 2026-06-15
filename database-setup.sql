-- ==============================================
-- Wizard Database Setup Script for pgAdmin
-- ==============================================

-- Step 1: Create the database (run this in pgAdmin Query Tool connected to 'postgres' database)
CREATE DATABASE wizard;

-- ==============================================
-- NOTE: The tables below will be AUTO-CREATED by Spring Boot JPA
-- when you run the backend. You do NOT need to run these manually.
-- They are here for reference only.
-- ==============================================

-- Step 2: Connect to wizard, then these tables will be auto-created:

-- Users table
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

-- Events table
CREATE TABLE IF NOT EXISTS events (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    event_date VARCHAR(255) NOT NULL
);

-- Registrations table
CREATE TABLE IF NOT EXISTS registrations (
    id BIGSERIAL PRIMARY KEY,
    student_name VARCHAR(255) NOT NULL,
    event_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL
);

-- ==============================================
-- Sample seed data (auto-inserted by DataSeeder.java)
-- ==============================================
-- INSERT INTO users (name, email, password, role) VALUES ('Admin', 'admin@eventhub.com', 'admin123', 'Admin');
-- INSERT INTO events (name, event_date) VALUES ('Tech Summit 2026', '2026-06-15');
-- INSERT INTO events (name, event_date) VALUES ('AI Workshop', '2026-06-22');
-- INSERT INTO events (name, event_date) VALUES ('Hackathon Spring 2026', '2026-07-10');
