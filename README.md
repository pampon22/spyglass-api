# Spyglass API

Spring Boot REST API for savings goals, used by [Spyglass UI](https://github.com/pampon22/spyglass-ui). It validates goal requests and stores goals in MySQL. This repository is the backend only.

## Quick start

Prerequisites: JDK 27, the checked-in Maven wrapper, and a disposable local MySQL schema. Spring Boot 4.2 manages the framework dependencies.

Set your local configuration explicitly before starting the service. Use a dedicated schema and account for development; never point a local test or setup command at a shared database.

| Environment variable | Local example or purpose |
| --- | --- |
| `SPRING_DATASOURCE_URL` | `jdbc:mysql://127.0.0.1:3306/spyglass`; create the schema first |
| `SPRING_DATASOURCE_USERNAME` | Your local database account |
| `SPRING_DATASOURCE_PASSWORD` | Your local database password, supplied outside version control |
| `SPRING_JPA_HIBERNATE_DDL_AUTO` | `update` for an empty disposable schema only, or `validate` when the schema already exists |
| `SERVER_PORT` | Optional, defaults to `8080` |

```sh
./mvnw spring-boot:run
curl -i http://localhost:8080/goal
```

On Windows use `mvnw.cmd spring-boot:run`. See [architecture and API contract](docs/architecture.md) for request fields and UI integration gaps.

## Build and test

```sh
./mvnw clean verify
```

The existing Spring MVC smoke test loads the application with an in-memory H2 database in MySQL compatibility mode and checks both collection URL spellings. It does not require MySQL or production credentials, and it does not prove MySQL equivalence. The build produces `target/spyglass-api-0.0.1-SNAPSHOT.jar`; run it with the same local environment settings using `java -jar`.

This is a local/demo service: do not expose it publicly without reviewing access control and cross-origin configuration.
