# Pet Adoption Center API

A RESTful backend for managing pet adoptions, built with Spring Boot 4, Spring Security, JWT authentication, and PostgreSQL.

---

## Features

- Stateless JWT authentication — users register and log in to receive a token used on all subsequent requests
- Custom Spring Security filter chain that validates JWT on every protected request
- PostgreSQL persistence via Spring Data JPA and Hibernate
- Input validation on all request bodies using Jakarta Bean Validation
- Layered architecture: Controller, Service, Repository

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 26 |
| Framework | Spring Boot 4.1.0 |
| Security | Spring Security + JWT (JJWT) |
| Persistence | Spring Data JPA + Hibernate |
| Database | PostgreSQL |
| Validation | Jakarta Bean Validation |
| Build | Maven |

---

## API Endpoints

### Auth — public

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and receive a JWT |

### Pets — requires JWT

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/pets` | List all pets |
| GET | `/api/pets/available` | List unadopted pets |
| GET | `/api/pets/{id}` | Get a pet by ID |
| POST | `/api/pets` | Add a new pet |
| PATCH | `/api/pets/{id}/adopt` | Mark a pet as adopted |
| DELETE | `/api/pets/{id}` | Delete a pet |

---

## Project Structure

```
src/main/java/com/example/demo/
├── controller/
│   ├── AuthController.java
│   ├── PetController.java
│   └── UserController.java
├── model/
│   ├── User.java
│   ├── Pet.java
│   └── AuthRequest.java
├── service/
│   ├── UserService.java
│   └── PetService.java
├── Repo/
│   ├── UserRepository.java
│   └── PetRepository.java
└── security/
    ├── JwtUtil.java
    └── JwtAuthFilter.java
```

---

## Running Locally

Clone the repo and configure your database credentials:

```bash
cp .env.example src/main/resources/application.properties
```

Fill in your PostgreSQL connection details and JWT secret, then run:

```bash
./mvnw spring-boot:run
```

The server starts at `http://localhost:8080`.

### Quick test

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"john","password":"secret123"}'
```

---

## Notes

- Passwords are stored as BCrypt hashes, never in plain text
- The JWT secret is loaded from `application.properties`, not hardcoded
- Tokens expire after 24 hours by default

---

## Planned Improvements

- Return JWT token in the login response body
- Add a refresh token endpoint
- Role-based access control (admin vs regular user)
- Swagger / OpenAPI documentation
- Docker and docker-compose setup
- Unit and integration tests
