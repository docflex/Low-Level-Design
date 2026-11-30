-- Student * ---- * Course  ->  two entity tables + one junction table.
-- Tested with SQLite (sqlite3); the same DDL works in MySQL/PostgreSQL with minor type changes.

PRAGMA foreign_keys = ON;

CREATE TABLE student (
    id   INTEGER PRIMARY KEY,
    name TEXT    NOT NULL
);

CREATE TABLE course (
    id    INTEGER PRIMARY KEY,
    name  TEXT    NOT NULL,
    price INTEGER NOT NULL
);

-- Junction table: one row per enrolment. The pair (student_id, course_id) is the primary key,
-- so a student can't enrol in the same course twice. Data about the enrolment itself
-- (like the date) lives here.
CREATE TABLE student_course (
    student_id  INTEGER NOT NULL REFERENCES student (id),
    course_id   INTEGER NOT NULL REFERENCES course (id),
    enrolled_on TEXT    NOT NULL,
    PRIMARY KEY (student_id, course_id)
);

INSERT INTO student VALUES (1, 'Rehber'), (2, 'Aman');
INSERT INTO course  VALUES (10, 'LLD', 5000), (20, 'HLD', 6000);
INSERT INTO student_course VALUES (1, 10, '2026-11-01'), (1, 20, '2026-11-05'), (2, 10, '2026-11-02');

-- Which courses is each student enrolled in?
SELECT s.name AS student, c.name AS course, sc.enrolled_on
FROM student_course sc
JOIN student s ON s.id = sc.student_id
JOIN course  c ON c.id = sc.course_id
ORDER BY s.name, c.name;
