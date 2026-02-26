-- Create Database
CREATE DATABASE IF NOT EXISTS smartstudent;
USE smartstudent;

-- Create Students Table
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    roll_no VARCHAR(50) UNIQUE NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(15),
    marks DOUBLE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert Sample Data
INSERT INTO students (name, roll_no, department, email, phone, marks) VALUES
('Rito Kumar', 'CS001', 'Computer Science', 'rito@example.com', '9876543210', 85.5),
('Albin Joseph', 'CS002', 'Computer Science', 'albin@example.com', '9876543211', 92.0),
('Arun Raj', 'EC001', 'Electronics', 'arun@example.com', '9876543212', 78.5),
('Rejith Kumar', 'ME001', 'Mechanical', 'rejith@example.com', '9876543213', 88.0),
('Alex Thomas', 'CS003', 'Computer Science', 'alex@example.com', '9876543214', 95.5);
