CREATE TABLE events (
      id          BIGSERIAL PRIMARY KEY,
      name        VARCHAR(120) NOT NULL,
      description TEXT,
      venue       VARCHAR(200) NOT NULL,
      starts_at   TIMESTAMPTZ NOT NULL,
      capacity    INT NOT NULL CHECK (capacity > 0),
      created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
  );
