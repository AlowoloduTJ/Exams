-- Sample Data for CEMS
-- Note: Passwords are hashed with BCrypt, default password: 'password123'
-- Hash: $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy

-- Insert Sample Faculties
INSERT INTO faculties (name, code, description) VALUES
('Faculty of Engineering', 'ENG', 'Faculty of Engineering and Technology'),
('Faculty of Science', 'SCI', 'Faculty of Natural Sciences'),
('Faculty of Arts', 'ART', 'Faculty of Arts and Humanities'),
('Faculty of Social Sciences', 'SOC', 'Faculty of Social Sciences'),
('Faculty of Medicine', 'MED', 'Faculty of Medicine and Health Sciences'),
('Faculty of Law', 'LAW', 'Faculty of Law'),
('Faculty of Education', 'EDU', 'Faculty of Education'),
('Faculty of Management Sciences', 'MGT', 'Faculty of Management and Business Administration');

-- Insert Sample Departments
INSERT INTO departments (faculty_id, name, code, description) VALUES
-- Engineering
(1, 'Computer Engineering', 'CPE', 'Department of Computer Engineering'),
(1, 'Electrical Engineering', 'EEE', 'Department of Electrical and Electronics Engineering'),
(1, 'Mechanical Engineering', 'MCE', 'Department of Mechanical Engineering'),
(1, 'Civil Engineering', 'CVE', 'Department of Civil Engineering'),
-- Science
(2, 'Mathematics', 'MAT', 'Department of Mathematics'),
(2, 'Physics', 'PHY', 'Department of Physics'),
(2, 'Chemistry', 'CHE', 'Department of Chemistry'),
(2, 'Biology', 'BIO', 'Department of Biological Sciences'),
-- Arts
(3, 'English', 'ENG', 'Department of English'),
(3, 'History', 'HIS', 'Department of History'),
(3, 'Philosophy', 'PHI', 'Department of Philosophy'),
-- Social Sciences
(4, 'Economics', 'ECO', 'Department of Economics'),
(4, 'Political Science', 'POL', 'Department of Political Science'),
(4, 'Sociology', 'SOC', 'Department of Sociology'),
-- Medicine
(5, 'Medicine and Surgery', 'MBS', 'Department of Medicine and Surgery'),
(5, 'Nursing', 'NUR', 'Department of Nursing'),
-- Management
(8, 'Accounting', 'ACC', 'Department of Accounting'),
(8, 'Business Administration', 'BUS', 'Department of Business Administration'),
(8, 'Banking and Finance', 'BNF', 'Department of Banking and Finance');

-- Insert Sample Subjects
INSERT INTO subjects (department_id, name, code, description) VALUES
-- Computer Engineering
(1, 'Data Structures and Algorithms', 'CPE301', 'Introduction to data structures and algorithm design'),
(1, 'Database Systems', 'CPE302', 'Database design and management'),
(1, 'Software Engineering', 'CPE303', 'Software development methodologies'),
(1, 'Computer Networks', 'CPE304', 'Network protocols and architecture'),
(1, 'Operating Systems', 'CPE305', 'Operating system concepts and design'),
-- Mathematics
(5, 'Calculus I', 'MAT201', 'Differential and integral calculus'),
(5, 'Linear Algebra', 'MAT202', 'Vector spaces and linear transformations'),
(5, 'Statistics', 'MAT203', 'Statistical methods and probability'),
-- Physics
(6, 'Mechanics', 'PHY201', 'Classical mechanics'),
(6, 'Electromagnetism', 'PHY202', 'Electric and magnetic fields'),
-- Chemistry
(7, 'Organic Chemistry', 'CHE201', 'Organic compounds and reactions'),
(7, 'Physical Chemistry', 'CHE202', 'Chemical thermodynamics and kinetics'),
-- English
(9, 'English Literature', 'ENG201', 'Survey of English literature'),
(9, 'Creative Writing', 'ENG202', 'Creative writing techniques'),
-- Economics
(13, 'Microeconomics', 'ECO201', 'Individual economic behavior'),
(13, 'Macroeconomics', 'ECO202', 'Aggregate economic behavior'),
-- Accounting
(18, 'Financial Accounting', 'ACC201', 'Principles of financial accounting'),
(18, 'Cost Accounting', 'ACC202', 'Cost measurement and control');

-- Insert Setup Configuration (Email addresses for result distribution)
INSERT INTO setup_config (config_key, config_value, description) VALUES
('vice_chancellor_email', 'vc@university.edu', 'Vice Chancellor email address'),
('registrar_email', 'registrar@university.edu', 'Registrar email address'),
('bursar_email', 'bursar@university.edu', 'University Bursar email address'),
('librarian_email', 'librarian@university.edu', 'University Librarian email address'),
('faculty_dean_email', 'dean@university.edu', 'Faculty Dean email address (template)'),
('faculty_exam_officer_email', 'exam.officer@university.edu', 'Faculty Exam Officer email address'),
('department_exam_officer_email', 'dept.exam@university.edu', 'Department Exam Officer email address (template)'),
('course_lecturer_email', 'lecturer@university.edu', 'Course Lecturer email address (template)'),
('dvc_academic_email', 'dvc.academic@university.edu', 'Deputy Vice Chancellor Academic email address'),
('min_questions_threshold', '300', 'Minimum number of questions required for exam'),
('variance_threshold_percentage', '10', 'Variance threshold percentage for essay scoring'),
('focus_loss_threshold_seconds', '2', 'Focus loss threshold in seconds'),
('noise_warning_threshold_seconds', '4', 'Noise warning threshold in seconds'),
('noise_logout_threshold_seconds', '15', 'Noise logout threshold in seconds');

-- Insert Default Admin
INSERT INTO admins (username, email, password_hash, full_name, role, status) VALUES
('admin', 'admin@cems.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'System Administrator', 'ADMIN', 'ACTIVE');

-- Insert Sample Examiners
INSERT INTO examiners (full_name, email, password_hash, faculty_id, department_id, specialization, status) VALUES
('Prof. John Smith', 'john.smith@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1, 1, 'Computer Science, Algorithms', 'ACTIVE'),
('Dr. Mary Johnson', 'mary.johnson@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1, 1, 'Software Engineering', 'ACTIVE'),
('Prof. David Brown', 'david.brown@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2, 5, 'Mathematics, Statistics', 'ACTIVE'),
('Dr. Sarah Williams', 'sarah.williams@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2, 6, 'Physics, Quantum Mechanics', 'ACTIVE'),
('Prof. Michael Davis', 'michael.davis@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 3, 9, 'English Literature', 'ACTIVE'),
('Dr. Emily Wilson', 'emily.wilson@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 4, 13, 'Economics, Microeconomics', 'ACTIVE'),
('Prof. Robert Miller', 'robert.miller@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 8, 18, 'Accounting, Financial Accounting', 'ACTIVE'),
('Dr. Lisa Anderson', 'lisa.anderson@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1, 2, 'Electrical Engineering', 'ACTIVE'),
('Prof. James Taylor', 'james.taylor@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2, 7, 'Chemistry, Organic Chemistry', 'ACTIVE'),
('Dr. Patricia Martinez', 'patricia.martinez@university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2, 8, 'Biology, Molecular Biology', 'ACTIVE');

-- Insert Sample Students
INSERT INTO students (matric_number, full_name, email, password_hash, faculty_id, department_id, class_attendance, continuous_assessment_score, status) VALUES
('ENG/2019/001', 'John Doe', 'john.doe@student.university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1, 1, 85.50, 72.00, 'ACTIVE'),
('ENG/2019/002', 'Jane Smith', 'jane.smith@student.university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1, 1, 90.00, 78.50, 'ACTIVE'),
('ENG/2019/003', 'Michael Brown', 'michael.brown@student.university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 1, 2, 88.00, 75.00, 'ACTIVE'),
('SCI/2019/001', 'Sarah Johnson', 'sarah.johnson@student.university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2, 5, 92.00, 80.00, 'ACTIVE'),
('SCI/2019/002', 'David Williams', 'david.williams@student.university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 2, 6, 87.50, 73.50, 'ACTIVE'),
('ART/2019/001', 'Emily Davis', 'emily.davis@student.university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 3, 9, 91.00, 79.00, 'ACTIVE'),
('SOC/2019/001', 'Robert Wilson', 'robert.wilson@student.university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 4, 13, 89.00, 76.50, 'ACTIVE'),
('MGT/2019/001', 'Lisa Miller', 'lisa.miller@student.university.edu', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 8, 18, 86.50, 74.00, 'ACTIVE');
