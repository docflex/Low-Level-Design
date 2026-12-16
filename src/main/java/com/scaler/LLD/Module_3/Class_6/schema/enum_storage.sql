-- Two ways to store an enum (GateType: ENTRY / EXIT) in a table (SQLite). Run:
--   sqlite3 :memory: < enum_storage.sql

PRAGMA foreign_keys = ON;
.mode column
.headers on

-- ============ 1. The value itself, as text ============
CREATE TABLE gates_text (id INTEGER PRIMARY KEY, name TEXT NOT NULL, gate_type TEXT NOT NULL);
INSERT INTO gates_text VALUES (1, 'E1', 'ENTRY'), (2, 'E2', 'Entry'), (3, 'X1', 'EXIT');
SELECT '1. text accepts ''Entry'': the query misses E2' AS query;
SELECT name FROM gates_text WHERE gate_type = 'ENTRY';

-- ============ 1b. Text, limited to the allowed values ============
CREATE TABLE gates_checked (
    id         INTEGER PRIMARY KEY,
    name       TEXT NOT NULL,
    gate_type  TEXT NOT NULL CHECK (gate_type IN ('ENTRY', 'EXIT'))
);
INSERT INTO gates_checked VALUES (1, 'E1', 'ENTRY'), (2, 'X1', 'EXIT');

-- ============ 2. A lookup table ============
CREATE TABLE gate_types (id INTEGER PRIMARY KEY, value TEXT NOT NULL UNIQUE);
INSERT INTO gate_types VALUES (1, 'ENTRY'), (2, 'EXIT');
CREATE TABLE gates (
    id            INTEGER PRIMARY KEY,
    name          TEXT NOT NULL,
    gate_type_id  INTEGER NOT NULL REFERENCES gate_types(id)
);
INSERT INTO gates VALUES (1, 'E1', 1), (2, 'E2', 1), (3, 'X1', 2);
SELECT '2a. reading a gate''s type now needs a join' AS query;
SELECT g.name, t.value AS gate_type FROM gates g JOIN gate_types t ON t.id = g.gate_type_id;
UPDATE gate_types SET value = 'ENTRANCE' WHERE id = 1;
SELECT '2b. rename ENTRY -> ENTRANCE: ' || changes() || ' row changed' AS query;
SELECT g.name, t.value AS gate_type FROM gates g JOIN gate_types t ON t.id = g.gate_type_id;

-- ============ These must FAIL ============
SELECT '3. expected failures: CHECK, then FOREIGN KEY' AS query;
INSERT INTO gates_checked VALUES (3, 'E2', 'Entry');
INSERT INTO gates VALUES (4, 'E9', 7);
