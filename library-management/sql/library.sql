CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

CREATE TABLE IF NOT EXISTS users (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email     VARCHAR(255) NOT NULL UNIQUE,
    password  VARCHAR(255) NOT NULL,              -- BCrypt hash
    role      VARCHAR(20)  NOT NULL CHECK (role IN ('ADMIN','MEMBER'))
);

CREATE TABLE IF NOT EXISTS books (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    title            VARCHAR(255) NOT NULL,
    author           VARCHAR(255) NOT NULL,
    isbn             VARCHAR(255),
    total_copies     INT NOT NULL CHECK (total_copies >= 0),
    available_copies INT NOT NULL CHECK (available_copies >= 0)
);

CREATE TABLE IF NOT EXISTS borrowings (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT   NOT NULL,
    book_id     BIGINT   NOT NULL,
    borrowed_at DATETIME NOT NULL,
    returned_at DATETIME NULL,                    -- NULL = still borrowed
    CONSTRAINT fk_borrow_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_borrow_book FOREIGN KEY (book_id) REFERENCES books(id)
);

-- Default admin: admin@library.com / Admin@123
INSERT INTO users (full_name, email, password, role) VALUES
('Library Admin', 'admin@library.com', '$2b$10$nWW7qc4ZFLootdssgf9z9esLAmSPFo3picIpXdmFpdZbonUSzFKt.', 'ADMIN');

-- Sample books
INSERT INTO books (title, author, isbn, total_copies, available_copies) VALUES
('Clean Code',      'Robert C. Martin', '9780132350884', 3, 3),
('Effective Java',  'Joshua Bloch',     '9780134685991', 2, 2),
('Head First Java', 'Kathy Sierra',     '9781491910771', 1, 1);
