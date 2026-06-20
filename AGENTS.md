# factory_cursor / CRM Pro

A single full-stack sample product, **CRM Pro**, split into two packages:

- `backend/` — Java 21 + Spring Boot 3.3.5 REST API, **in-memory persistence** (data seeded on startup, reset on every restart). Built with Maven.
- `frontend/` — React 18 + TypeScript + Vite 5 SPA (Tailwind + shadcn/ui). Built with npm.

See `README.md` for full feature/endpoint docs.

## Cursor Cloud specific instructions

### Services

| Service | Dir | Dev command | Port | Notes |
| --- | --- | --- | --- | --- |
| Backend API | `backend/` | `mvn spring-boot:run` | 8080 | In-memory data; seeded on startup |
| Frontend SPA | `frontend/` | `npm run dev` | 5173 | Vite proxies `/api/*` → `localhost:8080` |

Both services must run for end-to-end use. Start the backend first so the frontend's `/api` proxy has a target.

### Non-obvious caveats

- **Maven is a system dependency** (installed via apt: `maven`, v3.8.7). It is NOT in the repo (no `mvnw` wrapper) and NOT installed by the update script. Java 21 is preinstalled on the VM. If `mvn` is missing on a fresh VM, run `sudo apt-get install -y maven`.
- **Persistence is purely in-memory** (`ConcurrentHashMap`). Any data created through the UI/API is lost when the backend restarts and the seed data is re-applied. Do not expect created records to survive a backend restart.
- **No database / Docker / auth** — the app needs only Java+Maven and Node+npm; there are no external services to start.
- **No backend tests** exist (`backend/src/test` is absent), so `mvn test` runs zero tests. `mvn -q -B compile` is the backend build/verify step.
- **Frontend has no separate lint script.** `npm run build` runs `tsc -b && vite build`, which serves as the type-check/build/verify step. `npm run dev` is the dev server.
- CORS allowed origins are configured via `crm.cors.allowed-origins` in `backend/src/main/resources/application.properties` (defaults to the Vite dev server origins).
