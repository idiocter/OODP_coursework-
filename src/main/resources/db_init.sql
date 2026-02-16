USE quiz_db;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    email VARCHAR(255) UNIQUE,
    status VARCHAR(50) DEFAULT 'Active'
);

CREATE TABLE IF NOT EXISTS quizzes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    category VARCHAR(255),
    level VARCHAR(50) DEFAULT 'Beginner',
    status VARCHAR(50) DEFAULT 'Active'
);

CREATE TABLE IF NOT EXISTS questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    quiz_id INT,
    question_text TEXT NOT NULL,
    option_a TEXT NOT NULL,
    option_b TEXT NOT NULL,
    option_c TEXT NOT NULL,
    option_d TEXT NOT NULL,
    correct_answer TEXT NOT NULL,
    difficulty VARCHAR(50) DEFAULT 'Beginner',
    FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE CASCADE
);

-- Ensure columns exist in case tables were created in older versions
SET @col_exists = (SELECT COUNT(*) FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'users' AND column_name = 'first_name');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE users ADD COLUMN first_name VARCHAR(255)', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @col_exists = (SELECT COUNT(*) FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'users' AND column_name = 'last_name');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE users ADD COLUMN last_name VARCHAR(255)', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @col_exists = (SELECT COUNT(*) FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'users' AND column_name = 'email');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE users ADD COLUMN email VARCHAR(255) UNIQUE', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @col_exists = (SELECT COUNT(*) FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'users' AND column_name = 'status');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE users ADD COLUMN status VARCHAR(50) DEFAULT ''Active''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @col_exists = (SELECT COUNT(*) FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'quizzes' AND column_name = 'level');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE quizzes ADD COLUMN level VARCHAR(50) DEFAULT ''Beginner''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @col_exists = (SELECT COUNT(*) FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'quizzes' AND column_name = 'status');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE quizzes ADD COLUMN status VARCHAR(50) DEFAULT ''Active''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @col_exists = (SELECT COUNT(*) FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'questions' AND column_name = 'difficulty');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE questions ADD COLUMN difficulty VARCHAR(50) DEFAULT ''Beginner''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

CREATE TABLE IF NOT EXISTS attempts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    quiz_id INT,
    score INT,
    total_marks INT,
    attempt_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    time_taken INT DEFAULT 0,
    quiz_level VARCHAR(50),
    quiz_category VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (quiz_id) REFERENCES quizzes(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS competitors (
    id INT PRIMARY KEY,
    first_name VARCHAR(255),
    middle_name VARCHAR(255),
    last_name VARCHAR(255),
    level VARCHAR(50),
    country VARCHAR(50),
    score1 INT,
    score2 INT,
    score3 INT,
    score4 INT,
    score5 INT
);

-- Default users
INSERT IGNORE INTO users (id, username, password, role, first_name, last_name, email, status) VALUES (1, 'admin', 'admin123', 'ADMIN', 'System', 'Admin', 'admin@quiz.com', 'Active');
INSERT IGNORE INTO users (id, username, password, role, first_name, last_name, email, status) VALUES (2, 'user', 'user123', 'USER', 'Default', 'User', 'user@quiz.com', 'Active');
