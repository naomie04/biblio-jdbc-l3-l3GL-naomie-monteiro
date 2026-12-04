-- =========================================
-- PROJET : GESTION DE BIBLIOTHEQUE
-- Base de données : bibliotheque
-- SGBD : MySQL
-- =========================================

CREATE DATABASE IF NOT EXISTS bibliotheque;

USE bibliotheque;

-- =========================================
-- 1. TABLE CATEGORY
-- =========================================

CREATE TABLE category (
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          label VARCHAR(100) NOT NULL UNIQUE
) ENGINE=InnoDB;

-- =========================================
-- 2. TABLE AUTHOR
-- =========================================

CREATE TABLE author (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        last_name VARCHAR(100) NOT NULL,
                        first_name VARCHAR(100),
                        nationality VARCHAR(60)
) ENGINE=InnoDB;

-- =========================================
-- 3. TABLE BOOK
-- =========================================

CREATE TABLE book (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      isbn VARCHAR(17) NOT NULL UNIQUE,
                      title VARCHAR(255) NOT NULL,
                      publication_year INT,
                      publisher VARCHAR(150),
                      page_count INT,
                      total_copies INT NOT NULL,
                      available_copies INT NOT NULL,
                      category_id INT NOT NULL,
                      author_id INT NOT NULL,

                      CHECK (page_count IS NULL OR page_count > 0),
                      CHECK (total_copies >= 0),
                      CHECK (available_copies BETWEEN 0 AND total_copies),

                      FOREIGN KEY (category_id)
                          REFERENCES category(id),

                      FOREIGN KEY (author_id)
                          REFERENCES author(id)

) ENGINE=InnoDB;

-- =========================================
-- 4. TABLE STUDENT
-- =========================================

CREATE TABLE student (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         student_number VARCHAR(20) NOT NULL UNIQUE,
                         last_name VARCHAR(100) NOT NULL,
                         first_name VARCHAR(100) NOT NULL,
                         email VARCHAR(150) NOT NULL UNIQUE,
                         program VARCHAR(100),
                         level VARCHAR(2),

                         CHECK (level IN ('L1', 'L2', 'L3', 'M1', 'M2'))

) ENGINE=InnoDB;

-- =========================================
-- 5. TABLE LOAN
-- =========================================

CREATE TABLE loan (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      student_id INT NOT NULL,
                      book_id INT NOT NULL,
                      loan_date DATE NOT NULL DEFAULT (CURRENT_DATE),
                      due_date DATE NOT NULL,
                      return_date DATE,
                      penalty INT DEFAULT 0,

                      FOREIGN KEY (student_id)
                          REFERENCES student(id),

                      FOREIGN KEY (book_id)
                          REFERENCES book(id)

) ENGINE=InnoDB;

-- =========================================
-- VERIFICATION
-- =========================================

SHOW TABLES;