CREATE KEYSPACE IF NOT EXISTS ticketing
    WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1};

CREATE TABLE IF NOT EXISTS ticketing.event (
    id uuid PRIMARY KEY,
    name text,
    description text,
    venue text,
    artist_id uuid
);

CREATE TABLE IF NOT EXISTS ticketing.event_seat (
    event_id uuid,
    seat_id text,
    status text,
    PRIMARY KEY ((event_id), seat_id)
);
