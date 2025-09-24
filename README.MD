# EV Dealer Management API

Electric Vehicle Dealer Management System (evm) – a Spring Boot REST API for account/authentication and dealership operations.

The service uses PostgreSQL for persistence, Spring Security with JWT for auth, and Springdoc/OpenAPI for API docs.

## Tech stack

- Java 21, Gradle
- Spring Boot 3.5 (Web, Validation, Data JPA, Security)
- PostgreSQL (JDBC + Hikari)
- JWT (jjwt)
- Springdoc OpenAPI (Swagger UI)

## Prerequisites

- Windows (commands below use cmd.exe)
- JDK 21 installed (or use the Gradle wrapper with JDK 21)
- PostgreSQL 16+ available locally or via Docker
- Docker Desktop (optional, for containerized runs)

## Configuration overview

Default active profile defined in `application.yml` is `dev`, but the Gradle `bootRun` task sets `SPRING_PROFILES_ACTIVE` to `local` if not provided. For local development, explicitly set `SPRING_PROFILES_ACTIVE=dev` before running.

Key defaults in `application-dev.yml`:

- Server: `PORT=8080`, `CONTEXT_PATH=/api/v1`
- DB: `DB_HOST=localhost`, `DB_PORT=5432`, `DB_NAME=evm`, `DB_USER=postgres`, `DB_PASSWORD=12345`
- JPA: `hibernate.ddl-auto=update` (auto create/update schema in dev)
- Swagger UI: available at `/swagger-ui` under the context path
- JWT:
  - `JWT_ACCESS_KEY` and `JWT_REFRESH_KEY` (no defaults – set your own secrets)
  - `JWT_ACCESS_EX=3000`, `JWT_REFRESH_EX=8000` (seconds)
- CORS/hosts: `ORIGIN_ALLOWS`, `BASE_HOST`, `FRONTEND_URL`, `DEVELOP_MODE=true`

Production profile (`prod`) expects environment variables and enables Flyway (migrations), with `ddl-auto=validate`.

## Run PostgreSQL locally via Docker (no install)

A `docker-compose.yml` is included to run PostgreSQL 16 with a persistent volume.

Start the database:

```cmd
docker compose up -d
```

Verify it’s healthy:

```cmd
docker compose ps

```

You should see `evm-db` healthy and listening on port 5432.

Connect your app to this DB (running the API on your host):

```cmd
set DB_HOST=localhost
set DB_PORT=5432
set DB_NAME=evm_db
set DB_USER=postgres
set DB_PASSWORD=12345
set JWT_ACCESS_KEY=your-dev-access-secret
set JWT_REFRESH_KEY=your-dev-refresh-secret
set SPRING_PROFILES_ACTIVE=dev
gradlew.bat bootRun
```

Common maintenance:

- Stop containers (keep data):

  ```cmd
  docker compose down

  ```

- Reset database (removes the named volume and data):

  ```cmd
  docker compose down -v

  ```

- If port 5432 is busy, change the port mapping in `docker-compose.yml` to e.g. `"5433:5432"` and set `DB_PORT=5433`.

## Quick start (local, without Docker)

1) Start PostgreSQL (use your local installation or run a container; see the Docker section below for a quick one-liner).
2) Set environment variables (at least the JWT secrets and the profile).
3) Run the application.

Base URLs (with defaults):

- API: <http://localhost:8080/api/v1>
- Swagger UI: <http://localhost:8080/api/v1/swagger-ui>
- OpenAPI JSON: <http://localhost:8080/api/v1/api-docs>

### Run with Gradle (dev profile)

- Ensure DB is reachable (default `localhost:5432`, db `evm`, user `postgres`, pwd `12345`).
- Launch:

```cmd
set JWT_ACCESS_KEY=your-dev-access-secret
set JWT_REFRESH_KEY=your-dev-refresh-secret
set SPRING_PROFILES_ACTIVE=dev
gradlew.bat bootRun
```

Note: The Gradle `bootRun` task defaults `SPRING_PROFILES_ACTIVE` to `local` if not set. Always set `SPRING_PROFILES_ACTIVE=dev` for the dev configuration.

### Build a runnable JAR

Run tests and build:

```cmd
gradlew.bat clean test build
```

Run the JAR (dev profile):

```cmd
set JWT_ACCESS_KEY=your-dev-access-secret
set JWT_REFRESH_KEY=your-dev-refresh-secret
set SPRING_PROFILES_ACTIVE=dev
java -jar build\libs\api-1.0.0-SNAPSHOT.jar
```

Run the JAR (prod profile):

```cmd
set SPRING_PROFILES_ACTIVE=prod
set DB_URL=jdbc:postgresql://<host>:<port>/<db>
set DB_USER=<user>
set DB_PASSWORD=<password>
set JWT_ACCESS_KEY=<prod-access-secret>
set JWT_REFRESH_KEY=<prod-refresh-secret>
java -jar build\libs\api-1.0.0-SNAPSHOT.jar
```

## Quick start with Docker (API) and PostgreSQL

There is no docker-compose file in this repository for the API service. Use the commands below to run DB + API in Docker.

```cmd
 docker compose -f '.docker/compose.local.yaml' --profile local up -d --build
```

1) Create a network (optional but recommended)

```cmd
docker network create evm-net
```

2) Start PostgreSQL (container)

```cmd
docker run -d --name evm-db --network evm-net -p 5432:5432 -e POSTGRES_DB=evm -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=12345 postgres:16
```

3) Build the API image

```cmd
docker build -t evm-api:local .
```

4) Run the API container (dev-like settings)

```cmd
docker run -d --name evm-api --network evm-net -p 8080:8080 -e DB_HOST=evm-db -e DB_PORT=5432 -e DB_NAME=evm -e DB_USER=postgres -e DB_PASSWORD=12345 -e JWT_ACCESS_KEY=your-dev-access-secret -e JWT_REFRESH_KEY=your-dev-refresh-secret evm-api:local
```

Tips:

- If you run the API on your host (not in Docker), use `DB_HOST=localhost`.
- If you run the API in Docker but the database is on your host, use `DB_HOST=host.docker.internal` on Windows.

## Environment variables (dev profile)

- Server
  - `PORT` (default 8080)
  - `CONTEXT_PATH` (default /api/v1)
- Database
  - `DB_HOST` (default localhost)
  - `DB_PORT` (default 5432)
  - `DB_NAME` (default evm)
  - `DB_USER` (default postgres)
  - `DB_PASSWORD` (default 12345)
  - `JDBC_DB_URL` (optional; if set, takes precedence in URL assembly)
- Security/JWT
  - `JWT_ACCESS_KEY` (required – no default)
  - `JWT_REFRESH_KEY` (required – no default)
  - `JWT_ACCESS_EX` (default 3000 seconds)
  - `JWT_REFRESH_EX` (default 8000 seconds)
- CORS/Hosts
  - `ORIGIN_ALLOWS` (comma-separated)
  - `BASE_HOST`
  - `DEVELOP_MODE` (default true)
  - `FRONTEND_URL`
  - `SWAGGER_CONTEXT_PATH` (default /api/v1)
  - `SWAGGER_HOST`

Production profile (`prod`):

- `DB_URL` (full JDBC URL), `DB_USER`, `DB_PASSWORD`
- Flyway is enabled; provide migrations on the classpath (e.g., `classpath:db/migration`)

## Testing

Run tests:

```cmd
gradlew.bat test
```

View test reports:

```text
build\reports\tests\test\index.html
```

## Useful endpoints

- Health: `GET /actuator/health`
- Info: `GET /actuator/info`
- Swagger UI: `GET /swagger-ui` (under the context path)
- OpenAPI: `GET /api-docs` (under the context path)

With default context path, these are served under `/api/v1`.

## Troubleshooting

- Port already in use
  - Change `PORT` env var or stop the process using 8080
- Cannot connect to database
  - Verify `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`
  - If running API in Docker and DB on host, try `DB_HOST=host.docker.internal`
- JWT errors (missing/invalid)
  - Ensure `JWT_ACCESS_KEY` and `JWT_REFRESH_KEY` are set to non-empty secrets
- Wrong profile / missing dev settings
  - `bootRun` defaults to `SPRING_PROFILES_ACTIVE=local` when not set. Explicitly set `SPRING_PROFILES_ACTIVE=dev` to load `application-dev.yml`.
- Swagger not loading
  - Check the context path and use: <http://localhost:8080/api/v1/swagger-ui>

## Notes

- There is no `.docker/compose.local.yaml` in this repo for the API service. If you maintain a separate compose file, adapt the environment variables above to your compose service definitions.
- In dev, schema is managed by JPA (`ddl-auto=update`). In prod, Flyway is enabled and JPA validation is used.
