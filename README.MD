# EV Dealer Management API

Electric Vehicle Dealer Management System (evm) – a Spring Boot REST API for account/authentication and dealership operations.

The service uses PostgreSQL for persistence, Spring Security with JWT for authentication, and Springdoc/OpenAPI for API documentation.

## Tech stack

- Java 21, Gradle
- Spring Boot 3.5 (Web, Validation, Data JPA, Security, Actuator)
- PostgreSQL (JDBC + Hikari)
- JWT (jjwt)
- Springdoc/OpenAPI (Swagger UI)

## Prerequisites

- Windows (the commands below use cmd.exe)
- JDK 21 installed (or use the Gradle wrapper with JDK 21)
- PostgreSQL 16+ available locally or via Docker
- Docker Desktop (optional, for containerized runs)

- Server
  - PORT: `8080`
  - CONTEXT_PATH: `/api/v1`
  - ADDRESS_HOST: `0.0.0.0`
- Database (PostgreSQL)
  - URL: `${JDBC_DB_URL:jdbc:postgresql}://${DB_HOST:localhost}:${DB_PORT:5432}/${DB_NAME:evm_db}`
  - DB_USER: `postgres`, DB_PASSWORD: `12345`, DB_NAME: `evm_db` (defaults)
- JPA/Hibernate
  - `hibernate.ddl-auto=update` (automatically create/update schema on startup)
  - `defer-datasource-initialization=true` (initialize JPA first, then load SQL data)
- Database initialization by scripts (always enabled)
  - `spring.sql.init.mode=always`
  - `schema.sql` and `data.sql` are loaded at startup
  - `schema.sql` creates Postgres extensions: `uuid-ossp`, `pgcrypto`
- Security / JWT
  - JWT_ACCESS_KEY: has a default (demo)
  - JWT_REFRESH_KEY: required to be set (no default)
- Swagger
  - API docs: `/api-docs`
  - Swagger UI: `/swagger-ui`

## Structure & related files

- Server: `PORT=8080`, `CONTEXT_PATH=/api/v1`
- DB: `DB_HOST=localhost`, `DB_PORT=5432`, `DB_NAME=evm`, `DB_USER=postgres`, `DB_PASSWORD=12345`
- JPA: `hibernate.ddl-auto=update` (auto create/update schema in dev)
- Swagger UI: available at `/swagger-ui` under the context path
- JWT:
  - `JWT_ACCESS_KEY` and `JWT_REFRESH_KEY` (no defaults – set your own secrets)
  - `JWT_ACCESS_EX=3000`, `JWT_REFRESH_EX=8000` (seconds)
- CORS/hosts: `ORIGIN_ALLOWS`, `BASE_HOST`, `FRONTEND_URL`, `DEVELOP_MODE=true`

## Quick start (local, without Docker)

Run PostgreSQL locally via Docker (no install)

1) Ensure the database is ready (defaults: `localhost:5432`, database `evm_db`, user `postgres`, password `12345`).
2) Set environment variables (Windows cmd.exe):

```cmd
set JWT_ACCESS_KEY=your-dev-access-secret
set JWT_REFRESH_KEY=your-dev-refresh-secret
rem Adjust DB connection if different from defaults
set DB_HOST=localhost
set DB_PORT=5432
set DB_NAME=evm_db
set DB_USER=postgres
set DB_PASSWORD=12345
```

3) Run the application:

```cmd
gradlew.bat bootRun
```

After startup:
- API: http://localhost:8080/api/v1
- Swagger UI: http://localhost:8080/api/v1/swagger-ui
- OpenAPI JSON: http://localhost:8080/api/v1/api-docs

## Run PostgreSQL + API with Docker Compose

There are compose files in the `.docker` directory.

1) Create the external network (the compose file requires it):

```cmd
docker network create evm-network
```

2) Start services (API + DB):

```cmd
docker compose -f .docker\compose.yaml --env-file .env up -d --build
```

3) Check status:

```cmd
docker compose -f .docker\compose.yaml ps
```

Defaults:
- API listens on `8080` on the host
- DB service name `evm_db` (PostgreSQL), database `evm_db`

## Build JAR and run

Build and run tests:

```cmd
gradlew.bat clean test build
```

Run the JAR:

```cmd
set JWT_ACCESS_KEY=your-dev-access-secret
set JWT_REFRESH_KEY=your-dev-refresh-secret
java -jar build\libs\api-1.0.0-SNAPSHOT.jar
```

## Useful environment variables

- Server
  - `PORT` (default 8080)
  - `CONTEXT_PATH` (default /api/v1)
  - `ADDRESS_HOST` (default 0.0.0.0)
- Database
  - `DB_HOST` (default localhost or Docker service name: evm_db)
  - `DB_PORT` (default 5432)
  - `DB_NAME` (default evm_db)
  - `DB_USER` (default postgres)
  - `DB_PASSWORD` (default 12345)
  - `JDBC_DB_URL` (default jdbc:postgresql – only change if necessary)
- JWT
  - `JWT_ACCESS_KEY` (must be set in production)
  - `JWT_REFRESH_KEY` (must be set, no default)
  - `JWT_ACCESS_EX` (default 3000 seconds)
  - `JWT_REFRESH_EX` (default 8000 seconds)
- CORS/Swagger
  - `ORIGIN_ALLOWS`, `BASE_HOST`, `FRONTEND_URL`, `SWAGGER_CONTEXT_PATH`, `SWAGGER_HOST`, `DEVELOP_MODE`

Note: The `.env` currently contains a key named `ADDRESS-HOST` (with a dash) – the application reads `ADDRESS_HOST` (with an underscore). Use the underscore form for the variable to take effect.

## Useful endpoints

- Health: `GET /actuator/health`
- Info: `GET /actuator/info`
- Swagger UI: `GET /swagger-ui` (under the context path)
- OpenAPI JSON: `GET /api-docs` (under the context path)

With the default context path, full paths are `/api/v1/...`.

- If Swagger does not show up
  - Check the context path: http://localhost:8080/api/v1/swagger-ui

## Additional notes

- `.docker/compose.local.yaml` is a reference. You may need to align variable names (for example `DB_USER` vs `DB_USERNAME`) before use.
- The default JWT keys in the repository are for development only. Replace them with your own secrets in production.
