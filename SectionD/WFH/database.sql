CREATE DATABASE IF NOT EXISTS training_institute_db;
USE training_institute_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    department VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(100),
    course_fee DECIMAL(10,2),
    duration INT
);

CREATE TABLE IF NOT EXISTS enrollments (
    enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    course_id INT,
    amount_paid DECIMAL(10,2),
    enrollment_status VARCHAR(30),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

INSERT INTO students(student_name,email,phone,department) VALUES
('Arun','arun@gmail.com','9876543210','Java'),
('Priya','priya@gmail.com','9876543211','Python'),
('Kiran','kiran@gmail.com','9876543212','AI&DS');

INSERT INTO courses(course_name,course_fee,duration) VALUES
('Java Full Stack',25000,6),
('Python Programming',15000,4),
('Data Science',30000,8);

INSERT INTO enrollments(student_id,course_id,amount_paid,enrollment_status) VALUES
(1,1,15000,'Active'),
(2,2,10000,'Active'),
(3,3,20000,'Active');
