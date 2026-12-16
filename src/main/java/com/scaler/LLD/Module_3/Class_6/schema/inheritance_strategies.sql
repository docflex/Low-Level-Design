-- Three ways to store an inheritance hierarchy (SQLite). Run:  sqlite3 :memory: < inheritance_strategies.sql
--
--   Pen (id, name, cost)
--    |-- BallPen (refill)
--    '-- GelPen  (ink_color)

PRAGMA foreign_keys = ON;
.mode column
.headers on

-- ============ 1. One table for the whole hierarchy (single table) ============
-- Every column of every class, plus a type column saying which kind of pen each row is.
CREATE TABLE pens_single (
    id         INTEGER PRIMARY KEY,
    pen_type   TEXT NOT NULL CHECK (pen_type IN ('BALL', 'GEL')),
    name       TEXT NOT NULL,
    cost       INTEGER NOT NULL,
    refill     TEXT,              -- only ball pens; NULL for gel pens
    ink_color  TEXT               -- only gel pens; NULL for ball pens
);
INSERT INTO pens_single VALUES (1, 'BALL', 'Reynolds 045', 10, 'Blue 0.7mm', NULL),
                               (2, 'GEL',  'Pilot G2',     60, NULL,         'Black'),
                               (3, 'BALL', 'Cello Gripper', 15, 'Black 0.6mm', NULL);
SELECT '1a. single table: no join, NULLs in other types'' columns' AS query;
SELECT * FROM pens_single;
-- refill can't be NOT NULL (gel pens have none), so a ball pen without a refill gets in:
INSERT INTO pens_single VALUES (4, 'BALL', 'Broken pen', 10, NULL, 'Red');
SELECT '1b. accepted: a BALL pen with no refill, with ink' AS query;
SELECT id, pen_type, refill, ink_color FROM pens_single WHERE id = 4;

-- ============ 2. One full table per class ============
-- Each table repeats id, name and cost.
CREATE TABLE pens_full      (id INTEGER PRIMARY KEY, name TEXT NOT NULL, cost INTEGER NOT NULL);
CREATE TABLE ball_pens_full (id INTEGER PRIMARY KEY, name TEXT NOT NULL, cost INTEGER NOT NULL, refill TEXT NOT NULL);
CREATE TABLE gel_pens_full  (id INTEGER PRIMARY KEY, name TEXT NOT NULL, cost INTEGER NOT NULL, ink_color TEXT NOT NULL);
INSERT INTO pens_full      VALUES (1, 'Plain pen', 5);
INSERT INTO ball_pens_full VALUES (1, 'Reynolds 045', 10, 'Blue 0.7mm'), (2, 'Cello Gripper', 15, 'Black 0.6mm');
INSERT INTO gel_pens_full  VALUES (1, 'Pilot G2', 60, 'Black');
SELECT '2a. all pens: UNION ALL, one branch per table' AS query;
SELECT 'PEN' AS kind, id, name, cost FROM pens_full
UNION ALL SELECT 'BALL', id, name, cost FROM ball_pens_full
UNION ALL SELECT 'GEL',  id, name, cost FROM gel_pens_full;
SELECT '2b. ids unique only per table: three "pen 1"s' AS query;
SELECT COUNT(*) AS pens_with_id_1 FROM (SELECT id FROM pens_full UNION ALL SELECT id FROM ball_pens_full
                                        UNION ALL SELECT id FROM gel_pens_full) WHERE id = 1;

-- ============ 3. A parent table + one table per subclass (joined tables) ============
-- pens holds the common columns; ball_pens / gel_pens hold only their own, linked by pen_id.
-- pen_id is both the primary key and the foreign key: one ball_pens row per pen at most.
CREATE TABLE pens      (id INTEGER PRIMARY KEY, name TEXT NOT NULL, cost INTEGER NOT NULL);
CREATE TABLE ball_pens (pen_id INTEGER PRIMARY KEY REFERENCES pens(id), refill TEXT NOT NULL);
CREATE TABLE gel_pens  (pen_id INTEGER PRIMARY KEY REFERENCES pens(id), ink_color TEXT NOT NULL);
INSERT INTO pens VALUES (1, 'Reynolds 045', 10), (2, 'Pilot G2', 60), (3, 'Cello Gripper', 15);
INSERT INTO ball_pens VALUES (1, 'Blue 0.7mm'), (3, 'Black 0.6mm');
INSERT INTO gel_pens  VALUES (2, 'Black');
SELECT '3a. names of all pens: one table, no join' AS query;
SELECT name FROM pens;
SELECT '3b. a whole ball pen: parent JOIN child on pen_id' AS query;
SELECT p.id, p.name, p.cost, b.refill FROM pens p JOIN ball_pens b ON b.pen_id = p.id;

-- ============ These must FAIL ============
SELECT '4. expected failures: UNIQUE, then FOREIGN KEY' AS query;
INSERT INTO ball_pens VALUES (1, 'Red 0.7mm');
INSERT INTO ball_pens VALUES (9, 'Green 0.5mm');
-- Not caught by any constraint: pen 1 can ALSO get a gel_pens row (being both kinds at once).
