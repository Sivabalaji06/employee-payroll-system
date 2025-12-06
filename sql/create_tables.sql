CREATE DATABASE IF NOT EXISTS payroll_db;
USE payroll_db;

CREATE TABLE employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    role VARCHAR(100),
    hourly_rate DECIMAL(10,2)
);

CREATE TABLE attendance (
    id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id INT,
    date DATE,
    hours_worked DECIMAL(5,2),
    FOREIGN KEY (emp_id) REFERENCES employees(id)
);
