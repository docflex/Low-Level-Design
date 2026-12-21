-- BookMyShow schema, from the class diagram. Runs as-is in SQLite:  sqlite3 :memory: < bookmyshow_schema.sql
-- For MySQL: use BIGINT AUTO_INCREMENT ids, VARCHAR/ENUM types and DATETIME. The show table is called
-- `shows` because SHOW is a reserved word in MySQL.
PRAGMA foreign_keys = ON;

CREATE TABLE city (
    id   INTEGER PRIMARY KEY,
    name TEXT NOT NULL UNIQUE
);
CREATE TABLE theatre (
    id      INTEGER PRIMARY KEY,
    name    TEXT NOT NULL,
    city_id INTEGER NOT NULL REFERENCES city (id)
);
CREATE TABLE screen (
    id         INTEGER PRIMARY KEY,
    name       TEXT NOT NULL,
    theatre_id INTEGER NOT NULL REFERENCES theatre (id),
    status     TEXT NOT NULL CHECK (status IN ('OPERATIONAL', 'UNDER_MAINTENANCE'))
);
CREATE TABLE screen_feature (                       -- Screen 1 : M Feature (an enum list -> its own table)
    screen_id INTEGER NOT NULL REFERENCES screen (id),
    feature   TEXT NOT NULL CHECK (feature IN ('TWO_D', 'THREE_D', 'IMAX', 'FOUR_DX', 'DOLBY')),
    PRIMARY KEY (screen_id, feature)
);
CREATE TABLE seat (                                 -- no status, no price: both depend on the show
    id          INTEGER PRIMARY KEY,
    screen_id   INTEGER NOT NULL REFERENCES screen (id),
    seat_number TEXT NOT NULL,
    seat_type   TEXT NOT NULL CHECK (seat_type IN ('GOLD', 'SILVER', 'PLATINUM')),
    row_no      INTEGER NOT NULL,
    col_no      INTEGER NOT NULL,
    UNIQUE (screen_id, seat_number)
);
CREATE TABLE movie (
    id               INTEGER PRIMARY KEY,
    name             TEXT NOT NULL,
    duration_minutes INTEGER NOT NULL CHECK (duration_minutes > 0)
);
CREATE TABLE movie_feature (
    movie_id INTEGER NOT NULL REFERENCES movie (id),
    feature  TEXT NOT NULL CHECK (feature IN ('TWO_D', 'THREE_D', 'IMAX', 'FOUR_DX', 'DOLBY')),
    PRIMARY KEY (movie_id, feature)
);
CREATE TABLE movie_language (
    movie_id INTEGER NOT NULL REFERENCES movie (id),
    language TEXT NOT NULL,
    PRIMARY KEY (movie_id, language)
);
CREATE TABLE movie_genre (
    movie_id INTEGER NOT NULL REFERENCES movie (id),
    genre    TEXT NOT NULL,
    PRIMARY KEY (movie_id, genre)
);
CREATE TABLE movie_cast (
    movie_id    INTEGER NOT NULL REFERENCES movie (id),
    person_name TEXT NOT NULL,
    PRIMARY KEY (movie_id, person_name)
);
CREATE TABLE shows (
    id         INTEGER PRIMARY KEY,
    movie_id   INTEGER NOT NULL REFERENCES movie (id),
    screen_id  INTEGER NOT NULL REFERENCES screen (id),
    start_time TEXT NOT NULL,
    end_time   TEXT NOT NULL,
    feature    TEXT NOT NULL,
    status     TEXT NOT NULL CHECK (status IN ('SCHEDULED', 'CANCELLED', 'ENDED')),
    CHECK (end_time > start_time)
);
CREATE TABLE show_seat (                            -- Show M : M Seat, with the status of the pair
    id      INTEGER PRIMARY KEY,
    show_id INTEGER NOT NULL REFERENCES shows (id),
    seat_id INTEGER NOT NULL REFERENCES seat (id),
    status  TEXT NOT NULL CHECK (status IN ('AVAILABLE', 'BLOCKED', 'BOOKED')),
    UNIQUE (show_id, seat_id)
);
CREATE TABLE show_seat_type (                       -- the price of a seat type for a show
    id        INTEGER PRIMARY KEY,
    show_id   INTEGER NOT NULL REFERENCES shows (id),
    seat_type TEXT NOT NULL CHECK (seat_type IN ('GOLD', 'SILVER', 'PLATINUM')),
    price     INTEGER NOT NULL CHECK (price > 0),
    UNIQUE (show_id, seat_type)
);
CREATE TABLE users (
    id    INTEGER PRIMARY KEY,
    name  TEXT NOT NULL,
    email TEXT NOT NULL UNIQUE
);
CREATE TABLE ticket (
    id      INTEGER PRIMARY KEY,
    user_id INTEGER NOT NULL REFERENCES users (id),
    show_id INTEGER NOT NULL REFERENCES shows (id),
    amount  INTEGER NOT NULL CHECK (amount > 0),
    status  TEXT NOT NULL CHECK (status IN ('PENDING', 'CONFIRMED', 'CANCELLED'))
);
CREATE TABLE ticket_show_seat (                     -- Ticket 1 : M ShowSeat (up to 10, checked in code)
    ticket_id    INTEGER NOT NULL REFERENCES ticket (id),
    show_seat_id INTEGER NOT NULL REFERENCES show_seat (id),
    PRIMARY KEY (ticket_id, show_seat_id)
);
CREATE TABLE payment (                              -- Ticket 1 : M Payment (partial payments)
    id               INTEGER PRIMARY KEY,
    ticket_id        INTEGER NOT NULL REFERENCES ticket (id),
    amount           INTEGER NOT NULL CHECK (amount > 0),
    mode             TEXT NOT NULL CHECK (mode IN ('UPI', 'CARD', 'NET_BANKING')),
    status           TEXT NOT NULL CHECK (status IN ('SUCCESS', 'FAILED', 'PENDING')),
    reference_number TEXT NOT NULL UNIQUE
);

-- ---------------------------------------------------------------- sample data
INSERT INTO city VALUES (1, 'Bengaluru');
INSERT INTO theatre VALUES (1, 'PVR Phoenix', 1);
INSERT INTO screen VALUES (1, 'Screen 3', 1, 'OPERATIONAL');
INSERT INTO screen_feature VALUES (1, 'TWO_D'), (1, 'THREE_D'), (1, 'DOLBY');
WITH RECURSIVE r(n) AS (SELECT 1 UNION ALL SELECT n + 1 FROM r WHERE n < 4),
               c(n) AS (SELECT 1 UNION ALL SELECT n + 1 FROM c WHERE n < 5)
INSERT INTO seat (screen_id, seat_number, seat_type, row_no, col_no)
SELECT 1, substr('ABCD', r.n, 1) || c.n, CASE WHEN r.n <= 2 THEN 'GOLD' ELSE 'SILVER' END, r.n, c.n
FROM r CROSS JOIN c ORDER BY r.n, c.n;
INSERT INTO movie VALUES (1, 'Avengers: Doomsday', 150);
INSERT INTO movie_feature VALUES (1, 'TWO_D'), (1, 'THREE_D'), (1, 'IMAX');
INSERT INTO movie_language VALUES (1, 'English'), (1, 'Hindi');
INSERT INTO shows VALUES (1, 1, 1, '2026-12-24 18:00', '2026-12-24 20:30', 'TWO_D', 'SCHEDULED'),
                         (2, 1, 1, '2026-12-24 21:00', '2026-12-24 23:30', 'TWO_D', 'SCHEDULED');
INSERT INTO show_seat (show_id, seat_id, status) SELECT s.id, seat.id, 'AVAILABLE' FROM shows s CROSS JOIN seat;
INSERT INTO show_seat_type (show_id, seat_type, price) VALUES (1, 'GOLD', 300), (1, 'SILVER', 200),
                                                              (2, 'GOLD', 300), (2, 'SILVER', 200);
INSERT INTO users VALUES (1, 'Rehber', 'rehber@example.com'), (2, 'Abhishek', 'abhishek@example.com');

.mode column
.headers on

SELECT 'rows: ' || (SELECT count(*) FROM seat) || ' seats, ' || (SELECT count(*) FROM show_seat) || ' show_seat, '
       || (SELECT count(*) FROM show_seat_type) || ' show_seat_type' AS created;

-- Q1. Book A1 for the 6 PM show: block it only if it is still AVAILABLE (R8 in the database)
UPDATE show_seat SET status = 'BLOCKED'
WHERE show_id = 1 AND status = 'AVAILABLE' AND seat_id = (SELECT id FROM seat WHERE seat_number = 'A1');
SELECT 'Rehber blocks A1 @ 6 PM: rows changed = ' || changes() AS q1;
UPDATE show_seat SET status = 'BLOCKED'
WHERE show_id = 1 AND status = 'AVAILABLE' AND seat_id = (SELECT id FROM seat WHERE seat_number = 'A1');
SELECT 'Abhishek tries A1 @ 6 PM: rows changed = ' || changes() || ' (someone got there first)' AS q1;

-- Q2 (Quiz 2). Every ShowSeat row for seat A1 on Screen 3 today
SELECT ss.show_id, substr(s.start_time, 12) AS start, seat.seat_number, ss.status
FROM show_seat ss JOIN seat ON seat.id = ss.seat_id JOIN shows s ON s.id = ss.show_id
WHERE seat.seat_number = 'A1' ORDER BY s.start_time;

-- Q3. The seat map of the 6 PM show with prices: price comes from (show, seat type)
SELECT seat.seat_number, seat.seat_type, ss.status, sst.price
FROM show_seat ss
JOIN seat ON seat.id = ss.seat_id
JOIN show_seat_type sst ON sst.show_id = ss.show_id AND sst.seat_type = seat.seat_type
WHERE ss.show_id = 1 AND seat.row_no IN (1, 3) AND seat.col_no <= 2
ORDER BY seat.row_no, seat.col_no;

-- Q4. Raise GOLD for the 9 PM show to Rs 500 with show_seat_type: one row
UPDATE show_seat_type SET price = 500 WHERE show_id = 2 AND seat_type = 'GOLD';
SELECT 'price per (show, seat type): rows changed = ' || changes() AS q4;

-- Q5. The same change if the price lived on show_seat (the first idea): one row per GOLD seat, via a join
CREATE TABLE show_seat_priced AS SELECT ss.*, 300 AS price FROM show_seat ss;
UPDATE show_seat_priced SET price = 500
WHERE show_id = 2 AND seat_id IN (SELECT id FROM seat WHERE seat_type = 'GOLD');
SELECT 'price per (show, seat): rows changed = ' || changes() AS q5;

-- Q6 (Quiz 3). Matinee GOLD Rs 200, night GOLD Rs 350 on the same screen: two independent rows
INSERT INTO shows VALUES (3, 1, 1, '2026-12-24 12:00', '2026-12-24 14:30', 'TWO_D', 'SCHEDULED');
INSERT INTO show_seat_type (show_id, seat_type, price) VALUES (3, 'GOLD', 200);
UPDATE show_seat_type SET price = 350 WHERE show_id = 2 AND seat_type = 'GOLD';
SELECT sst.show_id, substr(s.start_time, 12) AS start, sst.seat_type, sst.price
FROM show_seat_type sst JOIN shows s ON s.id = sst.show_id
WHERE sst.seat_type = 'GOLD' AND sst.show_id IN (2, 3) ORDER BY s.start_time;

-- ---------------------------------------------------------------- these must all be rejected
.bail off
INSERT INTO show_seat (show_id, seat_id, status) VALUES (1, 1, 'AVAILABLE');          -- a 2nd row for (show 1, A1)
INSERT INTO show_seat_type (show_id, seat_type, price) VALUES (1, 'GOLD', 999);       -- a 2nd GOLD price for show 1
INSERT INTO show_seat_type (show_id, seat_type, price) VALUES (3, 'SILVER', 0);       -- a free seat type
INSERT INTO ticket VALUES (1, 1, 1, 300, 'PENDING');
INSERT INTO payment VALUES (1, 1, 300, 'CASH', 'SUCCESS', 'CASH-1');                  -- R11: online only
INSERT INTO seat (screen_id, seat_number, seat_type, row_no, col_no) VALUES (1, 'A1', 'GOLD', 1, 1);  -- A1 twice
