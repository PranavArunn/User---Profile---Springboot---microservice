# User Profile Service

A Spring Boot microservice for creating and managing user profiles through a REST API.

## Tech stack

Java 17+, Spring Boot 4.2, Spring Web, Spring Data JPA, Validation, H2, Maven

## Run

```bash
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

The app starts on `http://localhost:8080`. It uses an in-memory H2 database, so data is cleared on restart.

## API

Base path: `/api/v1/profiles`

| Method | Path | Description |
|---|---|---|
| POST | `/` | Create a profile |
| GET | `/{id}` | Get one profile |
| GET | `/?page=0&size=10` | List profiles |
| PUT | `/{id}` | Replace a profile |
| PATCH | `/{id}` | Update some fields |
| DELETE | `/{id}` | Delete a profile |

Paths are relative to the base path (for example, `POST /api/v1/profiles`).

Example request body:

```json
{
  "firstName": "Asha",
  "lastName": "Rao",
  "email": "asha@example.com",
  "phone": "1234567890",
  "bio": "Learning Spring Boot"
}
```

`firstName`, `lastName` and `email` are required. `email` must be unique.

## Test

```bash
./mvnw test
```

---

Made by Pranav Arun
