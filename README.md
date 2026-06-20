# CRM Pro

A sample Customer Relationship Management (CRM) application built as a full-stack
demo:

- **Frontend** — React + TypeScript + Vite, styled with Tailwind CSS and
  [shadcn/ui](https://ui.shadcn.com) component primitives.
- **Backend** — Java 21 + Spring Boot REST API with **in-memory persistence**
  (data is seeded on startup and reset every time the server restarts).

The dashboard is modeled after the provided design and includes KPI cards,
recent activity, a sales performance leaderboard, recently created contacts and
upcoming tasks.

![Dashboard](docs/dashboard.png)

## Project layout

```
.
├── backend/    # Spring Boot API (Maven)
└── frontend/   # React + Vite single-page app
```

## Features

- Dashboard with live KPIs computed from the in-memory data
- Contacts, Companies, Deals and Tasks list views
- Create (modal forms) and delete for each entity
- Client-side search/filtering per list
- Seeded sample data so every screen is populated on first run

## Prerequisites

- **Java 21+** and **Maven 3.8+** (the backend)
- **Node.js 18+** and **npm** (the frontend)

## Running the backend

```bash
cd backend
mvn spring-boot:run
```

The API starts on <http://localhost:8080>. Sample data is loaded automatically.

### Key endpoints

| Method | Path                  | Description                          |
| ------ | --------------------- | ------------------------------------ |
| GET    | `/api/dashboard`      | Aggregated dashboard payload         |
| GET    | `/api/contacts`       | List contacts                        |
| POST   | `/api/contacts`       | Create a contact                     |
| DELETE | `/api/contacts/{id}`  | Delete a contact                     |
| GET    | `/api/companies`      | List companies (also POST / DELETE)  |
| GET    | `/api/deals`          | List deals (also POST / DELETE)      |
| GET    | `/api/tasks`          | List tasks (also POST / DELETE)      |
| GET    | `/api/activities`     | List recent activities               |

CORS is enabled for the Vite dev server. Allowed origins can be configured via
`crm.cors.allowed-origins` in `backend/src/main/resources/application.properties`.

## Running the frontend

```bash
cd frontend
npm install
npm run dev
```

The app starts on <http://localhost:5173>. During development, requests to
`/api/*` are proxied to the backend on port 8080 (see `vite.config.ts`), so run
the backend alongside it.

To build a production bundle:

```bash
npm run build
```

### Pointing at a different API

The frontend uses the relative `/api` base by default. To target a fully
qualified backend URL, set `VITE_API_BASE_URL` (e.g. in a `.env` file):

```
VITE_API_BASE_URL=http://localhost:8080/api
```

## Notes

- Persistence is purely in-memory (`ConcurrentHashMap`), so any data you create
  through the UI is lost when the backend restarts and the seed data is
  re-applied. This keeps the sample dependency-free (no database required).
