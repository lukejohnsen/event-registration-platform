# Event Registration Platform

A REST API for browsing events and registering for them. It tracks remaining seats, blocks duplicate registrations, and won't oversell an event when several people go for the last seat at once.

**Status:** in progress. The backend API works today. An Angular frontend, waitlist, authentication and AWS deployment are planned.

## Stack

- Java 21, Spring Boot 4.2
- Spring Data JPA, Bean Validation, Flyway
- PostgreSQL 16 in Docker Compose

## Run it locally

You need Java 21 and Docker.

1. Create a `.env` file in the repo root. It is gitignored.

   ```
   POSTGRES_PASSWORD=choose-a-password
   ```

2. Start the database:

   ```
   docker compose up -d
   ```

3. Start the backend:

   ```
   cd backend
   ./mvnw spring-boot:run
   ```

The API runs at http://localhost:8080. Flyway creates the tables and adds a few sample events on first start.

## API

| Method | Path | Description |
|---|---|---|
| GET | `/api/events` | Upcoming events, soonest first |
| GET | `/api/events/{id}` | One event, including `seatsRemaining` |
| POST | `/api/events` | Create an event |
| POST | `/api/events/{id}/registrations` | Register for an event |

Example:

```
curl -X POST http://localhost:8080/api/events/1/registrations \
  -H "Content-Type: application/json" \
  -d '{"fullName": "Test Person", "email": "test@example.com"}'
```

## Errors

Errors use the `ProblemDetail` format (RFC 9457).

| Status | When |
|---|---|
| 400 | Invalid input. Failed validation includes `fieldErrors`. |
| 404 | The event doesn't exist |
| 409 | Already registered, event full, or event already started |

```json
{
  "title": "Bad Request",
  "status": 400,
  "detail": "Validation failed",
  "fieldErrors": {
    "name": "must not be blank",
    "capacity": "must be greater than 0"
  }
}
```

## Design notes

- **No overselling:** registering locks the event's row (`SELECT ... FOR UPDATE`), so registrations for the same event run one at a time.
- **No duplicate registrations:** the service checks first, and a unique constraint in the database backs it up.
- **Schema changes go through Flyway.** Hibernate only validates the schema.
- **Controllers return DTOs,** never JPA entities.
