-- Parking lot schema, second try (SQLite) -- with this class's ideas applied. Run:
--   sqlite3 :memory: < parking_lot_schema_v2.sql
--
--   * audit columns on every table (created_at, updated_at, created_by, updated_by)
--   * enums that can grow -> lookup tables (gate_types, vehicle_types, slot_assignment_strategy_types)
--   * small fixed enums   -> text limited by CHECK (statuses, payment mode / status)
--   * a spot fits several vehicle types and a type fits many spots -> a mapping table
--   * money as whole rupees (INTEGER), never a floating-point number

PRAGMA foreign_keys = ON;

-- ============ lookup tables ============
CREATE TABLE gate_types (id INTEGER PRIMARY KEY, value TEXT NOT NULL UNIQUE);
CREATE TABLE vehicle_types (id INTEGER PRIMARY KEY, value TEXT NOT NULL UNIQUE);
CREATE TABLE slot_assignment_strategy_types (id INTEGER PRIMARY KEY, value TEXT NOT NULL UNIQUE);

-- ============ the lot, its floors and spots ============
CREATE TABLE parking_lots (
    id                                INTEGER PRIMARY KEY,
    name                              TEXT NOT NULL,
    status                            TEXT NOT NULL CHECK (status IN ('OPEN', 'CLOSED', 'UNDER_MAINTENANCE')),
    slot_assignment_strategy_type_id  INTEGER NOT NULL REFERENCES slot_assignment_strategy_types(id),
    created_at TEXT NOT NULL, updated_at TEXT NOT NULL, created_by TEXT NOT NULL, updated_by TEXT NOT NULL
);

-- allowedVehicleTypes: a lot allows many types, a type is allowed in many lots -> mapping table
CREATE TABLE parking_lot_allowed_vehicle_types (
    parking_lot_id   INTEGER NOT NULL REFERENCES parking_lots(id),
    vehicle_type_id  INTEGER NOT NULL REFERENCES vehicle_types(id),
    PRIMARY KEY (parking_lot_id, vehicle_type_id)
);

CREATE TABLE floors (
    id              INTEGER PRIMARY KEY,
    parking_lot_id  INTEGER NOT NULL REFERENCES parking_lots(id),
    floor_number    TEXT NOT NULL,
    created_at TEXT NOT NULL, updated_at TEXT NOT NULL, created_by TEXT NOT NULL, updated_by TEXT NOT NULL,
    UNIQUE (parking_lot_id, floor_number)
);

CREATE TABLE parking_spots (
    id           INTEGER PRIMARY KEY,
    floor_id     INTEGER NOT NULL REFERENCES floors(id),
    spot_number  TEXT NOT NULL,
    status       TEXT NOT NULL CHECK (status IN ('EMPTY', 'OCCUPIED', 'UNDER_MAINTENANCE')),
    created_at TEXT NOT NULL, updated_at TEXT NOT NULL, created_by TEXT NOT NULL, updated_by TEXT NOT NULL,
    UNIQUE (floor_id, spot_number)
);

-- Quiz 3: a spot supports many vehicle types, a vehicle type is supported by many spots
CREATE TABLE spot_supported_vehicle_types (
    parking_spot_id  INTEGER NOT NULL REFERENCES parking_spots(id),
    vehicle_type_id  INTEGER NOT NULL REFERENCES vehicle_types(id),
    PRIMARY KEY (parking_spot_id, vehicle_type_id)
);

-- ============ gates and operators ============
CREATE TABLE operators (
    id             INTEGER PRIMARY KEY,
    employee_name  TEXT NOT NULL,
    email          TEXT NOT NULL UNIQUE,
    created_at TEXT NOT NULL, updated_at TEXT NOT NULL, created_by TEXT NOT NULL, updated_by TEXT NOT NULL
);

CREATE TABLE gates (
    id              INTEGER PRIMARY KEY,
    parking_lot_id  INTEGER NOT NULL REFERENCES parking_lots(id),
    gate_name       TEXT NOT NULL,
    gate_type_id    INTEGER NOT NULL REFERENCES gate_types(id),
    gate_status     TEXT NOT NULL CHECK (gate_status IN ('OPEN', 'CLOSED', 'UNDER_MAINTENANCE')),
    operator_id     INTEGER REFERENCES operators(id),            -- on duty now
    created_at TEXT NOT NULL, updated_at TEXT NOT NULL, created_by TEXT NOT NULL, updated_by TEXT NOT NULL,
    UNIQUE (parking_lot_id, gate_name)
);

-- ============ vehicles, tokens, bills, payments ============
CREATE TABLE vehicles (
    id               INTEGER PRIMARY KEY,
    owner_name       TEXT,
    vehicle_number   TEXT NOT NULL UNIQUE,
    vehicle_type_id  INTEGER NOT NULL REFERENCES vehicle_types(id),
    created_at TEXT NOT NULL, updated_at TEXT NOT NULL, created_by TEXT NOT NULL, updated_by TEXT NOT NULL
);

-- Token.parkingFloor has no column: spot -> floor is one join away.
CREATE TABLE tokens (
    id                INTEGER PRIMARY KEY,
    token_number      TEXT NOT NULL UNIQUE,
    entry_time        TEXT NOT NULL,
    vehicle_id        INTEGER NOT NULL REFERENCES vehicles(id),
    assigned_spot_id  INTEGER NOT NULL REFERENCES parking_spots(id),
    entry_gate_id     INTEGER NOT NULL REFERENCES gates(id),
    operator_id       INTEGER NOT NULL REFERENCES operators(id), -- who issued it (gates change shifts)
    created_at TEXT NOT NULL, updated_at TEXT NOT NULL, created_by TEXT NOT NULL, updated_by TEXT NOT NULL
);

CREATE TABLE bills (
    id            INTEGER PRIMARY KEY,
    token_id      INTEGER NOT NULL UNIQUE REFERENCES tokens(id),
    exit_time     TEXT NOT NULL,
    amount        INTEGER NOT NULL CHECK (amount >= 0),
    exit_gate_id  INTEGER NOT NULL REFERENCES gates(id),
    operator_id   INTEGER NOT NULL REFERENCES operators(id),
    bill_status   TEXT NOT NULL CHECK (bill_status IN ('GENERATED', 'PAID')),
    created_at TEXT NOT NULL, updated_at TEXT NOT NULL, created_by TEXT NOT NULL, updated_by TEXT NOT NULL
);

CREATE TABLE payments (
    id                INTEGER PRIMARY KEY,
    bill_id           INTEGER NOT NULL REFERENCES bills(id),
    mode              TEXT NOT NULL CHECK (mode IN ('CASH', 'UPI', 'ONLINE')),
    status            TEXT NOT NULL CHECK (status IN ('SUCCESS', 'FAILED', 'PENDING')),
    reference_number  TEXT,
    time              TEXT NOT NULL,
    amount            INTEGER NOT NULL CHECK (amount > 0),
    created_at TEXT NOT NULL, updated_at TEXT NOT NULL, created_by TEXT NOT NULL, updated_by TEXT NOT NULL
);

-- ============ sample data ============
INSERT INTO gate_types VALUES (1, 'ENTRY'), (2, 'EXIT');
INSERT INTO vehicle_types VALUES (1, 'TWO_WHEELER'), (2, 'THREE_WHEELER'), (3, 'FOUR_WHEELER');
INSERT INTO slot_assignment_strategy_types VALUES (1, 'NEAREST'), (2, 'LEAST_OCCUPIED_FLOOR');
INSERT INTO parking_lots VALUES (1, 'City Centre Parking', 'OPEN', 1,
    '2026-12-16 08:00', '2026-12-16 08:00', 'admin', 'admin');
INSERT INTO parking_lot_allowed_vehicle_types VALUES (1, 1), (1, 3);
INSERT INTO floors VALUES (1, 1, 'G', '2026-12-16 08:00', '2026-12-16 08:00', 'admin', 'admin');
INSERT INTO parking_spots VALUES
    (1, 1, 'G1', 'EMPTY',    '2026-12-16 08:00', '2026-12-16 08:00', 'admin', 'admin'),
    (2, 1, 'G2', 'OCCUPIED', '2026-12-16 08:00', '2026-12-16 10:15', 'admin', 'gate-E1'),
    (3, 1, 'G3', 'EMPTY',    '2026-12-16 08:00', '2026-12-16 08:00', 'admin', 'admin');
-- G1 is a bike spot; G2 and G3 are car spots that a bike also fits
INSERT INTO spot_supported_vehicle_types VALUES (1, 1), (2, 1), (2, 3), (3, 1), (3, 3);
INSERT INTO operators VALUES
    (1, 'Ravi',  'ravi.k@citycentre-parking.example',  '2026-12-16 08:00', '2026-12-16 08:00', 'admin', 'admin'),
    (2, 'Meena', 'meena.s@citycentre-parking.example', '2026-12-16 08:00', '2026-12-16 08:00', 'admin', 'admin');
INSERT INTO gates VALUES
    (1, 1, 'E1', 1, 'OPEN', 1, '2026-12-16 08:00', '2026-12-16 08:00', 'admin', 'admin'),
    (2, 1, 'X1', 2, 'OPEN', 2, '2026-12-16 08:00', '2026-12-16 08:00', 'admin', 'admin');
INSERT INTO vehicles VALUES (1, 'Asha', 'KA-01-1111', 3, '2026-12-16 10:15', '2026-12-16 10:15', 'gate-E1', 'gate-E1');
INSERT INTO tokens VALUES (1, 'T-001', '2026-12-16 10:15', 1, 2, 1, 1,
    '2026-12-16 10:15', '2026-12-16 10:15', 'gate-E1', 'gate-E1');
INSERT INTO bills VALUES (1, 1, '2026-12-16 12:40', 60, 2, 2, 'PAID',
    '2026-12-16 12:40', '2026-12-16 12:42', 'gate-X1', 'gate-X1');
INSERT INTO payments VALUES
    (1, 1, 'CASH', 'SUCCESS', NULL,           '2026-12-16 12:41', 20, '2026-12-16 12:41', '2026-12-16 12:41', 'gate-X1', 'gate-X1'),
    (2, 1, 'UPI',  'SUCCESS', 'UPI-REF-7781', '2026-12-16 12:41', 40, '2026-12-16 12:41', '2026-12-16 12:41', 'gate-X1', 'gate-X1');

-- ============ queries ============
.mode column
.headers on

SELECT '1. empty spots a TWO_WHEELER fits (any size)' AS query;
SELECT s.spot_number, f.floor_number
FROM parking_spots s
JOIN floors f ON f.id = s.floor_id
JOIN spot_supported_vehicle_types sv ON sv.parking_spot_id = s.id
JOIN vehicle_types vt ON vt.id = sv.vehicle_type_id
WHERE vt.value = 'TWO_WHEELER' AND s.status = 'EMPTY';

SELECT '2. each gate with its type and current operator' AS query;
SELECT g.gate_name, t.value AS gate_type, o.employee_name AS operator
FROM gates g JOIN gate_types t ON t.id = g.gate_type_id LEFT JOIN operators o ON o.id = g.operator_id;

SELECT '3. who last changed spot G2, and when' AS query;
SELECT spot_number, status, updated_at, updated_by FROM parking_spots WHERE spot_number = 'G2';

SELECT '4. bill T-001: amount and what was paid' AS query;
SELECT t.token_number, b.amount, SUM(p.amount) AS paid, b.bill_status
FROM bills b JOIN tokens t ON t.id = b.token_id JOIN payments p ON p.bill_id = b.id AND p.status = 'SUCCESS'
GROUP BY b.id;

-- ============ these must FAIL ============
SELECT '5. expected failures: FK, PRIMARY KEY, CHECK, UNIQUE' AS query;
INSERT INTO gates VALUES (3, 1, 'E9', 7, 'OPEN', 1, '2026-12-16 09:00', '2026-12-16 09:00', 'admin', 'admin');
INSERT INTO spot_supported_vehicle_types VALUES (2, 3);
INSERT INTO gates VALUES (4, 1, 'E2', 1, 'Open', 1, '2026-12-16 09:00', '2026-12-16 09:00', 'admin', 'admin');
INSERT INTO bills VALUES (2, 1, '2026-12-16 13:00', 0, 2, 2, 'GENERATED',
    '2026-12-16 13:00', '2026-12-16 13:00', 'gate-X1', 'gate-X1');
