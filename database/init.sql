CREATE TABLE IF NOT EXISTS bookings (
    booking_id UUID PRIMARY KEY,
    name VARCHAR(255),
    email VARCHAR(255),
    date DATE,
    start_time TIME,
    end_time TIME,
    no_of_participants INTEGER,
    status VARCHAR(20) CHECK (status IN ('PENDING', 'CONFIRMED', 'CANCELLED'))
);