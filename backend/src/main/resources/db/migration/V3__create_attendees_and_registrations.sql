 CREATE TABLE attendees (
      id     BIGSERIAL PRIMARY KEY,
      full_name VARCHAR(100) NOT NULL,
      email  VARCHAR(255) NOT NULL UNIQUE
  );

  CREATE TABLE registrations (
      id           BIGSERIAL PRIMARY KEY,
      attendee_id  BIGINT NOT NULL REFERENCES attendees(id),
      event_id     BIGINT NOT NULL REFERENCES events(id),
      status       VARCHAR(20) NOT NULL CHECK (status IN ('CONFIRMED', 'WAITLISTED', 'CANCELLED')),
      created_at   TIMESTAMPTZ NOT NULL DEFAULT now(),
      UNIQUE (event_id, attendee_id)
  );
