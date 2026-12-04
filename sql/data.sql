USE bibliotheque;

-- =========================================
-- 1. INSERTION DES 5 CATEGORIES
-- =========================================

INSERT INTO category (id, label) VALUES
                                     (1, 'Roman'),
                                     (2, 'Informatique'),
                                     (3, 'Science'),
                                     (4, 'Histoire'),
                                     (5, 'Développement personnel');


-- =========================================
-- 2. INSERTION DES 10 AUTEURS
-- =========================================

INSERT INTO author (id, last_name, first_name, nationality) VALUES
                                                                (1, 'Hugo', 'Victor', 'Française'),
                                                                (2, 'Camara', 'Laye', 'Guinéenne'),
                                                                (3, 'Sembene', 'Ousmane', 'Sénégalaise'),
                                                                (4, 'Diop', 'Cheikh Anta', 'Sénégalaise'),
                                                                (5, 'Orwell', 'George', 'Britannique'),
                                                                (6, 'Martin', 'Robert', 'Américaine'),
                                                                (7, 'Sow', 'Mariama', 'Sénégalaise'),
                                                                (8, 'Verne', 'Jules', 'Française'),
                                                                (9, 'Kiyosaki', 'Robert', 'Américaine'),
                                                                (10, 'Einstein', 'Albert', 'Allemande');


-- =========================================
-- 3. INSERTION DES 30 LIVRES
-- =========================================

INSERT INTO book
(id, isbn, title, publication_year, publisher, page_count,
 total_copies, available_copies, category_id, author_id)
VALUES
    (1, '9780000000001', 'Les Misérables', 1862, 'A. Lacroix', 1200, 5, 4, 1, 1),
    (2, '9780000000002', 'Notre-Dame de Paris', 1831, 'Gosselin', 600, 5, 5, 1, 1),
    (3, '9780000000003', 'Le Dernier Jour', 1829, 'Gosselin', 300, 4, 4, 1, 1),
    (4, '9780000000004', 'L Enfant noir', 1953, 'Plon', 250, 5, 4, 1, 2),
    (5, '9780000000005', 'Le Regard du roi', 1954, 'Plon', 280, 4, 4, 1, 2),
    (6, '9780000000006', 'Les Bouts de bois de Dieu', 1960, 'Le Livre Contemporain', 380, 6, 5, 1, 3),
    (7, '9780000000007', 'Xala', 1973, 'Presence Africaine', 180, 4, 4, 1, 3),
    (8, '9780000000008', 'La Noire de...', 1966, 'Presence Africaine', 150, 3, 3, 1, 3),
    (9, '9780000000009', '1984', 1949, 'Secker & Warburg', 328, 5, 4, 1, 5),
    (10, '9780000000010', 'La Ferme des animaux', 1945, 'Secker & Warburg', 150, 5, 5, 1, 5),

    (11, '9780000000011', 'Clean Code', 2008, 'Prentice Hall', 464, 5, 4, 2, 6),
    (12, '9780000000012', 'Clean Architecture', 2017, 'Pearson', 432, 4, 4, 2, 6),
    (13, '9780000000013', 'The Pragmatic Programmer', 1999, 'Addison-Wesley', 352, 4, 4, 2, 6),
    (14, '9780000000014', 'Introduction à Java', 2020, 'Dunod', 400, 5, 5, 2, 6),
    (15, '9780000000015', 'Programmation Python', 2021, 'Eyrolles', 350, 4, 4, 2, 6),
    (16, '9780000000016', 'Les algorithmes', 2019, 'Dunod', 320, 4, 4, 2, 6),

    (17, '9780000000017', 'Une brève histoire du temps', 1988, 'Bantam Books', 256, 5, 4, 3, 10),
    (18, '9780000000018', 'La relativité', 1916, 'Vieweg', 200, 4, 4, 3, 10),
    (19, '9780000000019', 'L Origine des espèces', 1859, 'John Murray', 500, 4, 4, 3, 10),
    (20, '9780000000020', 'Les bases de la physique', 2018, 'Dunod', 300, 3, 3, 3, 10),

    (21, '9780000000021', 'Nations nègres et culture', 1954, 'Presence Africaine', 500, 5, 4, 4, 4),
    (22, '9780000000022', 'Civilisation ou barbarie', 1981, 'Presence Africaine', 450, 4, 4, 4, 4),
    (23, '9780000000023', 'L Afrique précoloniale', 1960, 'Presence Africaine', 300, 3, 3, 4, 4),
    (24, '9780000000024', 'Le Sénégal contemporain', 2015, 'Harmattan', 280, 3, 3, 4, 7),

    (25, '9780000000025', 'Père riche, père pauvre', 1997, 'Warner Books', 336, 5, 4, 5, 9),
    (26, '9780000000026', 'L école des affaires', 2001, 'Warner Books', 300, 4, 4, 5, 9),
    (27, '9780000000027', 'Voyage au centre de la Terre', 1864, 'Hetzel', 300, 5, 5, 1, 8),
    (28, '9780000000028', 'Le Tour du monde en 80 jours', 1873, 'Hetzel', 280, 5, 4, 1, 8),
    (29, '9780000000029', 'Vingt mille lieues sous les mers', 1870, 'Hetzel', 450, 4, 4, 1, 8),
    (30, '9780000000030', 'Le Petit Prince', 1943, 'Reynal & Hitchcock', 96, 5, 5, 1, 1);


-- =========================================
-- 4. INSERTION DES 15 ETUDIANTS
-- =========================================

INSERT INTO student
(id, student_number, last_name, first_name, email, program, level)
VALUES
    (1, 'ETU001', 'Diallo', 'Amadou', 'amadou.diallo@example.com', 'Informatique', 'L1'),
    (2, 'ETU002', 'Sow', 'Fatou', 'fatou.sow@example.com', 'Informatique', 'L2'),
    (3, 'ETU003', 'Ndiaye', 'Moussa', 'moussa.ndiaye@example.com', 'Informatique', 'L3'),
    (4, 'ETU004', 'Fall', 'Aminata', 'aminata.fall@example.com', 'Informatique', 'M1'),
    (5, 'ETU005', 'Ba', 'Ibrahima', 'ibrahima.ba@example.com', 'Réseaux', 'L2'),
    (6, 'ETU006', 'Diop', 'Mariama', 'mariama.diop@example.com', 'Réseaux', 'L3'),
    (7, 'ETU007', 'Gueye', 'Ousmane', 'ousmane.gueye@example.com', 'Informatique', 'M2'),
    (8, 'ETU008', 'Faye', 'Awa', 'awa.faye@example.com', 'Gestion', 'L1'),
    (9, 'ETU009', 'Sarr', 'Mamadou', 'mamadou.sarr@example.com', 'Informatique', 'L3'),
    (10, 'ETU010', 'Cisse', 'Khadija', 'khadija.cisse@example.com', 'Réseaux', 'M1'),
    (11, 'ETU011', 'Camara', 'Abdoulaye', 'abdoulaye.camara@example.com', 'Gestion', 'L2'),
    (12, 'ETU012', 'Sy', 'Ndeye', 'ndeye.sy@example.com', 'Informatique', 'L1'),
    (13, 'ETU013', 'Kane', 'Moustapha', 'moustapha.kane@example.com', 'Réseaux', 'L3'),
    (14, 'ETU014', 'Thiam', 'Sokhna', 'sokhna.thiam@example.com', 'Gestion', 'M1'),
    (15, 'ETU015', 'Lo', 'Cheikh', 'cheikh.lo@example.com', 'Informatique', 'M2');


-- =========================================
-- 5. INSERTION DES 20 EMPRUNTS
-- Certains emprunts sont en retard.
-- =========================================

INSERT INTO loan
(id, student_id, book_id, loan_date, due_date, return_date, penalty)
VALUES
    (1, 1, 1, '2026-11-01', '2026-11-15', NULL, 0),
    (2, 2, 4, '2026-11-20', '2026-12-04', NULL, 0),
    (3, 3, 6, '2026-11-01', '2026-11-15', NULL, 0),
    (4, 4, 9, '2026-11-25', '2026-12-09', NULL, 0),
    (5, 5, 11, '2026-10-20', '2026-11-03', NULL, 0),
    (6, 6, 17, '2026-11-10', '2026-11-24', NULL, 0),
    (7, 7, 21, '2026-11-28', '2026-12-12', NULL, 0),
    (8, 8, 25, '2026-11-15', '2026-11-29', NULL, 0),
    (9, 9, 27, '2026-11-22', '2026-12-06', NULL, 0),
    (10, 10, 28, '2026-10-25', '2026-11-08', '2026-11-07', 0),
    (11, 11, 2, '2026-11-05', '2026-11-19', '2026-11-18', 0),
    (12, 12, 5, '2026-11-18', '2026-12-02', NULL, 0),
    (13, 13, 12, '2026-10-15', '2026-10-29', NULL, 0),
    (14, 14, 18, '2026-11-12', '2026-11-26', '2026-11-25', 0),
    (15, 15, 22, '2026-11-27', '2026-12-11', NULL, 0),
    (16, 1, 3, '2026-10-01', '2026-10-15', '2026-10-14', 0),
    (17, 2, 7, '2026-11-30', '2026-12-14', NULL, 0),
    (18, 3, 10, '2026-11-02', '2026-11-16', '2026-11-20', 2000),
    (19, 4, 13, '2026-11-08', '2026-11-22', NULL, 0),
    (20, 5, 19, '2026-11-29', '2026-12-13', NULL, 0);


-- =========================================
-- 6. VERIFICATION DES DONNEES
-- =========================================

SELECT COUNT(*) AS nombre_categories FROM category;
SELECT COUNT(*) AS nombre_auteurs FROM author;
SELECT COUNT(*) AS nombre_livres FROM book;
SELECT COUNT(*) AS nombre_etudiants FROM student;
SELECT COUNT(*) AS nombre_emprunts FROM loan;