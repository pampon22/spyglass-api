# Spyglass API architecture

This describes the code as it exists, not a planned deployment.

```mermaid
flowchart LR
    Client["Spyglass UI / HTTP client"] -->|"JSON over HTTP: /goal"| Controller["GoalController · Spring MVC"]
    Controller -->|"Validate request; call service"| Service["GoalService"]
    Service --> Repository["GoalRepository · Spring Data JPA"]
    Repository -->|"Hibernate via JDBC"| DB[("MySQL · goal")]
```

- `SpyglassApiApplication` boots the single Spring Boot process.
- `controllers/GoalController` exposes the API and maps HTTP responses.
- `services/GoalService` coordinates lookup and mutation; save and update are transactional.
- `repositories/GoalRepository` uses `JpaRepository<Goal, Integer>`. `models/Goal` maps to the `goal` table and its generated `goal_id`.
- H2 is test-only. There is no checked-in database migration history.

## API contract

| Method | Path | Current success response |
| --- | --- | --- |
| GET | `/goal` or `/goal/` | `200`, JSON array |
| GET | `/goal/{id}` | `200`, JSON goal; `404` if absent |
| POST | `/goal` or `/goal/` | `200`, saved JSON goal |
| PUT | `/goal/{id}` | `200`, updated JSON goal; `404` when lookup finds no goal |
| DELETE | `/goal/{id}` | `200`, empty body; `404` if absent |

Goal JSON uses `id`, `description`, `amount_needed`, `amount_saved`, and `complete_by`. The date uses ISO `YYYY-MM-DD` and must be today or later when validation runs; description cannot be blank. The two amounts are currently Java `double` values. Omit `id` on create; for update, send the same ID in the URL and the body because the controller checks the former and the service looks up the latter.

## Known gaps

- The UI also references `/goal/pie` and `image_URL`. This backend does not provide that route or persist an image URL; do not assume chart data or images round-trip.
- The goal controller uses an unrestricted `@CrossOrigin` annotation, and this service does not configure application authentication or per-user authorization. Keep it local or behind appropriate restrictions.
- The smoke test covers collection routing and context startup only; no live deployment, browser integration, or real MySQL verification is implied.
