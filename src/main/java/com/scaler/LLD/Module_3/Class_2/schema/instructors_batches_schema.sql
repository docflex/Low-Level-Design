-- Instructor 1 ---- * Batch  ->  the foreign key goes on the "many" side (batches).
-- Tested with SQLite: sqlite3 demo.db < instructors_batches_schema.sql

PRAGMA foreign_keys = ON;

CREATE TABLE instructors (
    id   TEXT    PRIMARY KEY,
    name TEXT    NOT NULL,
    age  INTEGER
);

-- Instructor.batches (a List, not a primitive) becomes this column on the other table.
CREATE TABLE batches (
    id            TEXT PRIMARY KEY,
    name          TEXT NOT NULL,
    instructor_id TEXT NOT NULL REFERENCES instructors (id)
);

INSERT INTO instructors VALUES ('i1', 'Rehber', 30), ('i2', 'Aman', 28);
INSERT INTO batches VALUES ('b1', 'LLD Morning', 'i1'), ('b2', 'LLD Evening', 'i1'), ('b3', 'HLD', 'i2');

-- How many batches does each instructor have?
SELECT i.name AS instructor, COUNT(b.id) AS batches
FROM instructors i
LEFT JOIN batches b ON b.instructor_id = i.id
GROUP BY i.id
ORDER BY i.name;
