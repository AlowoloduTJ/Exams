-- CEMS Database Schema
-- Examination Management System

-- Drop tables if they exist (in reverse order of dependencies)
DROP TABLE IF EXISTS proctoring_logs CASCADE;
DROP TABLE IF EXISTS essay_scores CASCADE;
DROP TABLE IF EXISTS essays CASCADE;
DROP TABLE IF EXISTS results CASCADE;
DROP TABLE IF EXISTS exam_sessions CASCADE;
DROP TABLE IF EXISTS exam_questions CASCADE;
DROP TABLE IF EXISTS questions CASCADE;
DROP TABLE IF EXISTS exams CASCADE;
DROP TABLE IF EXISTS students CASCADE;
DROP TABLE IF EXISTS examiners CASCADE;
DROP TABLE IF EXISTS admins CASCADE;
DROP TABLE IF EXISTS subjects CASCADE;
DROP TABLE IF EXISTS departments CASCADE;
DROP TABLE IF EXISTS faculties CASCADE;
DROP TABLE IF EXISTS setup_config CASCADE;
DROP TABLE IF EXISTS sessions CASCADE;

-- Faculties/Schools/Colleges
CREATE TABLE faculties (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    code VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Departments
CREATE TABLE departments (
    id BIGSERIAL PRIMARY KEY,
    faculty_id BIGINT NOT NULL REFERENCES faculties(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(faculty_id, code)
);

-- Subjects/Courses
CREATE TABLE subjects (
    id BIGSERIAL PRIMARY KEY,
    department_id BIGINT NOT NULL REFERENCES departments(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(department_id, code)
);

-- Setup Configuration
CREATE TABLE setup_config (
    id BIGSERIAL PRIMARY KEY,
    config_key VARCHAR(255) NOT NULL UNIQUE,
    config_value TEXT NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Admins
CREATE TABLE admins (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    role VARCHAR(50) DEFAULT 'ADMIN',
    status VARCHAR(20) DEFAULT 'ACTIVE',
    last_login TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Students
CREATE TABLE students (
    id BIGSERIAL PRIMARY KEY,
    matric_number VARCHAR(50) NOT NULL UNIQUE,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    passport_photo TEXT,
    faculty_id BIGINT NOT NULL REFERENCES faculties(id),
    department_id BIGINT NOT NULL REFERENCES departments(id),
    class_attendance DECIMAL(5,2) DEFAULT 0.00,
    continuous_assessment_score DECIMAL(5,2) DEFAULT 0.00,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    device_id VARCHAR(255),
    device_info TEXT,
    last_login TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Examiners
CREATE TABLE examiners (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    faculty_id BIGINT REFERENCES faculties(id),
    department_id BIGINT REFERENCES departments(id),
    specialization TEXT,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Exams
CREATE TABLE exams (
    id BIGSERIAL PRIMARY KEY,
    exam_name VARCHAR(255) NOT NULL,
    exam_type VARCHAR(50) NOT NULL, -- OBJECTIVE, ESSAY, MIXED
    subject_id BIGINT NOT NULL REFERENCES subjects(id),
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    duration_minutes INTEGER NOT NULL,
    total_questions INTEGER DEFAULT 0,
    total_points INTEGER DEFAULT 0,
    status VARCHAR(50) DEFAULT 'SCHEDULED', -- SCHEDULED, ONGOING, COMPLETED, CANCELLED
    randomize_questions BOOLEAN DEFAULT TRUE,
    faculty_id BIGINT REFERENCES faculties(id),
    department_id BIGINT REFERENCES departments(id),
    created_by BIGINT REFERENCES admins(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Questions
CREATE TABLE questions (
    id BIGSERIAL PRIMARY KEY,
    question_text TEXT NOT NULL,
    option_a TEXT NOT NULL,
    option_b TEXT NOT NULL,
    option_c TEXT NOT NULL,
    option_d TEXT NOT NULL,
    correct_answer VARCHAR(1) NOT NULL, -- A, B, C, D
    subject_id BIGINT NOT NULL REFERENCES subjects(id),
    points INTEGER DEFAULT 1,
    difficulty VARCHAR(20) DEFAULT 'MEDIUM', -- EASY, MEDIUM, HARD
    created_by BIGINT REFERENCES admins(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Exam Questions (Many-to-Many relationship)
CREATE TABLE exam_questions (
    id BIGSERIAL PRIMARY KEY,
    exam_id BIGINT NOT NULL REFERENCES exams(id) ON DELETE CASCADE,
    question_id BIGINT NOT NULL REFERENCES questions(id) ON DELETE CASCADE,
    question_order INTEGER NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(exam_id, question_id)
);

-- Sessions (for single device login)
CREATE TABLE sessions (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    user_type VARCHAR(50) NOT NULL, -- STUDENT, ADMIN, EXAMINER
    device_id VARCHAR(255) NOT NULL,
    device_info TEXT,
    token_hash VARCHAR(255) NOT NULL,
    ip_address VARCHAR(45),
    user_agent TEXT,
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(user_id, user_type, device_id)
);

-- Exam Sessions (Student's exam attempt)
CREATE TABLE exam_sessions (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES students(id),
    exam_id BIGINT NOT NULL REFERENCES exams(id),
    started_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    submitted_at TIMESTAMP,
    time_spent_seconds INTEGER DEFAULT 0,
    answers JSONB, -- Store student answers {questionId: "A", ...}
    auto_saved_data TEXT, -- Encrypted auto-saved progress
    status VARCHAR(50) DEFAULT 'IN_PROGRESS', -- IN_PROGRESS, SUBMITTED, TIMED_OUT
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(student_id, exam_id)
);

-- Essays (Scanned answer sheets)
CREATE TABLE essays (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES students(id),
    exam_id BIGINT NOT NULL REFERENCES exams(id),
    file_path TEXT NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    file_size BIGINT,
    mime_type VARCHAR(100),
    page_count INTEGER DEFAULT 1,
    word_count INTEGER DEFAULT 0,
    examiner_1_id BIGINT REFERENCES examiners(id),
    examiner_2_id BIGINT REFERENCES examiners(id),
    examiner_3_id BIGINT REFERENCES examiners(id),
    variance_flagged BOOLEAN DEFAULT FALSE,
    variance_percentage DECIMAL(5,2),
    fourth_examiner_id BIGINT REFERENCES examiners(id),
    status VARCHAR(50) DEFAULT 'PENDING', -- PENDING, IN_REVIEW, GRADED, FLAGGED
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Essay Scores (Scores from each examiner per page)
CREATE TABLE essay_scores (
    id BIGSERIAL PRIMARY KEY,
    essay_id BIGINT NOT NULL REFERENCES essays(id) ON DELETE CASCADE,
    examiner_id BIGINT NOT NULL REFERENCES examiners(id),
    page_number INTEGER NOT NULL,
    score DECIMAL(10,2) NOT NULL,
    cumulative_score DECIMAL(10,2) NOT NULL,
    comments TEXT,
    scored_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(essay_id, examiner_id, page_number)
);

-- Results
CREATE TABLE results (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES students(id),
    exam_id BIGINT NOT NULL REFERENCES exams(id),
    objective_score INTEGER DEFAULT 0,
    total_objective_points INTEGER DEFAULT 0,
    essay_score DECIMAL(10,2) DEFAULT 0.00,
    total_essay_points INTEGER DEFAULT 0,
    total_score DECIMAL(10,2) DEFAULT 0.00,
    total_points INTEGER DEFAULT 0,
    percentage DECIMAL(5,2) DEFAULT 0.00,
    grade VARCHAR(10),
    status VARCHAR(50) DEFAULT 'PENDING', -- PENDING, GRADED, APPROVED
    submitted_at TIMESTAMP,
    graded_at TIMESTAMP,
    variance_flagged BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(student_id, exam_id)
);

-- Proctoring Logs
CREATE TABLE proctoring_logs (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES students(id),
    exam_id BIGINT REFERENCES exams(id),
    session_id BIGINT REFERENCES exam_sessions(id),
    event_type VARCHAR(50) NOT NULL, -- FOCUS_LOST, NOISE_DETECTED, FACE_VERIFICATION_FAILED, LOGOUT
    event_description TEXT,
    severity VARCHAR(20) DEFAULT 'WARNING', -- INFO, WARNING, CRITICAL
    camera_active BOOLEAN,
    microphone_active BOOLEAN,
    speaker_active BOOLEAN,
    ip_address VARCHAR(45),
    user_agent TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for performance
CREATE INDEX idx_students_matric ON students(matric_number);
CREATE INDEX idx_students_faculty ON students(faculty_id);
CREATE INDEX idx_students_department ON students(department_id);
CREATE INDEX idx_students_device ON students(device_id);
CREATE INDEX idx_exams_subject ON exams(subject_id);
CREATE INDEX idx_exams_status ON exams(status);
CREATE INDEX idx_questions_subject ON questions(subject_id);
CREATE INDEX idx_exam_sessions_student ON exam_sessions(student_id);
CREATE INDEX idx_exam_sessions_exam ON exam_sessions(exam_id);
CREATE INDEX idx_results_student ON results(student_id);
CREATE INDEX idx_results_exam ON results(exam_id);
CREATE INDEX idx_essays_student ON essays(student_id);
CREATE INDEX idx_essays_exam ON essays(exam_id);
CREATE INDEX idx_sessions_user ON sessions(user_id, user_type);
CREATE INDEX idx_sessions_token ON sessions(token_hash);
CREATE INDEX idx_proctoring_student ON proctoring_logs(student_id);
CREATE INDEX idx_proctoring_exam ON proctoring_logs(exam_id);

-- Triggers for updated_at
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ language 'plpgsql';

CREATE TRIGGER update_faculties_updated_at BEFORE UPDATE ON faculties
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_departments_updated_at BEFORE UPDATE ON departments
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_subjects_updated_at BEFORE UPDATE ON subjects
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_admins_updated_at BEFORE UPDATE ON admins
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_students_updated_at BEFORE UPDATE ON students
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_examiners_updated_at BEFORE UPDATE ON examiners
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_exams_updated_at BEFORE UPDATE ON exams
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_questions_updated_at BEFORE UPDATE ON questions
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_exam_sessions_updated_at BEFORE UPDATE ON exam_sessions
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_essays_updated_at BEFORE UPDATE ON essays
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_results_updated_at BEFORE UPDATE ON results
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();
