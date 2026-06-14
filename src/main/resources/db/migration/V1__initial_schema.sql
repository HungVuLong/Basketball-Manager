CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(80) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(160) NOT NULL UNIQUE,
    role VARCHAR(30) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT chk_users_role CHECK (role IN ('ADMIN', 'COACH', 'STAFF', 'ACCOUNTANT'))
);

CREATE TABLE students (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(40) NOT NULL UNIQUE,
    full_name VARCHAR(160) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender VARCHAR(30) NOT NULL,
    phone VARCHAR(40),
    address TEXT,
    height NUMERIC(5,2),
    weight NUMERIC(5,2),
    join_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    CONSTRAINT chk_students_status CHECK (status IN ('ACTIVE', 'INACTIVE', 'SUSPENDED')),
    CONSTRAINT chk_students_height CHECK (height IS NULL OR height > 0),
    CONSTRAINT chk_students_weight CHECK (weight IS NULL OR weight > 0)
);

CREATE TABLE employees (
    id BIGSERIAL PRIMARY KEY,
    employee_code VARCHAR(40) NOT NULL UNIQUE,
    full_name VARCHAR(160) NOT NULL,
    role VARCHAR(30) NOT NULL,
    phone VARCHAR(40),
    email VARCHAR(160) NOT NULL UNIQUE,
    hire_date DATE NOT NULL,
    salary NUMERIC(12,2) NOT NULL,
    CONSTRAINT chk_employees_role CHECK (role IN ('ADMIN', 'COACH', 'STAFF', 'ACCOUNTANT')),
    CONSTRAINT chk_employees_salary CHECK (salary >= 0)
);

CREATE TABLE training_classes (
    id BIGSERIAL PRIMARY KEY,
    class_code VARCHAR(40) NOT NULL UNIQUE,
    class_name VARCHAR(160) NOT NULL,
    coach_id BIGINT REFERENCES employees(id),
    max_students INTEGER NOT NULL,
    level VARCHAR(30) NOT NULL,
    CONSTRAINT chk_classes_max_students CHECK (max_students > 0),
    CONSTRAINT chk_classes_level CHECK (level IN ('BEGINNER', 'INTERMEDIATE', 'ADVANCED'))
);

CREATE TABLE class_students (
    id BIGSERIAL PRIMARY KEY,
    class_id BIGINT NOT NULL REFERENCES training_classes(id) ON DELETE CASCADE,
    student_id BIGINT NOT NULL REFERENCES students(id) ON DELETE CASCADE,
    joined_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT uq_class_students_class_student UNIQUE (class_id, student_id)
);

CREATE TABLE attendance (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES students(id) ON DELETE CASCADE,
    class_id BIGINT NOT NULL REFERENCES training_classes(id) ON DELETE CASCADE,
    attendance_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    CONSTRAINT chk_attendance_status CHECK (status IN ('PRESENT', 'ABSENT', 'LATE')),
    CONSTRAINT uq_attendance_student_class_date UNIQUE (student_id, class_id, attendance_date)
);

CREATE TABLE payments (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES students(id) ON DELETE CASCADE,
    amount NUMERIC(12,2) NOT NULL,
    payment_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    CONSTRAINT chk_payments_status CHECK (status IN ('PAID', 'PENDING', 'OVERDUE')),
    CONSTRAINT chk_payments_amount CHECK (amount > 0)
);

CREATE INDEX idx_students_full_name ON students (LOWER(full_name));
CREATE INDEX idx_students_status ON students (status);
CREATE INDEX idx_employees_full_name ON employees (LOWER(full_name));
CREATE INDEX idx_training_classes_level ON training_classes (level);
CREATE INDEX idx_class_students_class_id ON class_students (class_id);
CREATE INDEX idx_class_students_student_id ON class_students (student_id);
CREATE INDEX idx_attendance_class_date ON attendance (class_id, attendance_date);
CREATE INDEX idx_attendance_student_date ON attendance (student_id, attendance_date);
CREATE INDEX idx_payments_student_date ON payments (student_id, payment_date);
CREATE INDEX idx_payments_status ON payments (status);
