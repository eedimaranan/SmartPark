-- =========================
-- PARKING LOTS
-- =========================

INSERT INTO parking_lot (lot_id, location, capacity, occupied_spaces, cost_per_minute)
VALUES ('L1', 'Main Entrance', 5, 2, 5.0);

-- =========================
-- VEHICLES (5 for L1, 3 for L2 conceptually)
-- =========================

INSERT INTO vehicle (license_plate, owner_name, vehicle_type)
VALUES ('ABC-101', 'Juan Dela Cruz', 'CAR');

INSERT INTO vehicle (license_plate, owner_name, vehicle_type)
VALUES ('ABC-102', 'Maria Santos', 'CAR');

INSERT INTO vehicle (license_plate, owner_name, vehicle_type)
VALUES ('ABC-103', 'Pedro Reyes', 'CAR');

INSERT INTO vehicle (license_plate, owner_name, vehicle_type)
VALUES ('ABC-104', 'Anna Lopez', 'CAR');

INSERT INTO vehicle (license_plate, owner_name, vehicle_type)
VALUES ('ABC-105', 'Mark Garcia', 'CAR');

INSERT INTO vehicle (license_plate, owner_name, vehicle_type)
VALUES ('XYZ-201', 'John Cruz', 'CAR');

INSERT INTO vehicle (license_plate, owner_name, vehicle_type)
VALUES ('XYZ-202', 'Lisa Kim', 'CAR');

INSERT INTO vehicle (license_plate, owner_name, vehicle_type)
VALUES ('XYZ-203', 'Daniel Lee', 'CAR');

-- =========================
-- PARKING RECORDS (ACTIVE = currently parked)
-- =========================

-- L1 (2 active vehicles)
INSERT INTO parking_record (id, check_in_time, check_out_time, status, vehicle_license_plate, parking_lot_lot_id)
VALUES (1, CURRENT_TIMESTAMP, NULL, 'ACTIVE', 'ABC-101', 'L1');

INSERT INTO parking_record (id, check_in_time, check_out_time, status, vehicle_license_plate, parking_lot_lot_id)
VALUES (2, CURRENT_TIMESTAMP, NULL, 'ACTIVE', 'ABC-102', 'L1');
