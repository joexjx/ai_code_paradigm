# Demo Architecture

Use this file after `webapp-demo-builder` triggers and you need a concise map of the reference implementation.

## Directory Map

```text
demo-webapp/
  backend/
    pom.xml
    src/main/java/com/example/app/
    src/main/resources/application.yml
    src/main/resources/db/changelog/
    src/main/resources/mapper/
  python/
    bridge_daemon.py
    scripts/text_analyzer.py
  frontend/
    package.json
    src/app/notes/page.tsx
    src/lib/notes-api.ts
```

## Backend

The backend is a Spring Boot app with:

- context path `/api`
- local port `18088`
- MyBatis mappers and XML SQL
- Liquibase master changelog plus additive changesets
- common `Result<T>` response envelope
- global exception handling
- CORS origins configured in `app.cors.allowed-origins`
- persistent Java-to-Python bridge configured under `app.python`

Core demo flow:

| Endpoint | Java files | Purpose |
|---|---|---|
| `GET /api/health` | `HealthController` | smoke check |
| `GET /api/notes` | `DemoNoteController`, `DemoNoteService`, `DemoNoteMapper` | list persisted notes |
| `POST /api/notes` | same plus `PythonBridgeService` | call Python analyzer and save result |
| `POST /api/python/call` | `PythonBridgeController` | generic bridge test endpoint |

## Database

The demo uses local MySQL 8 with database `demo_webapp`.

Schema files:

- `db/changelog/db.changelog-master.xml`
- `db/changelog/changes/001-create-example-item.xml`
- `db/changelog/changes/002-create-demo-note.xml`

Rule: add new changesets only. Do not edit changesets that may have run.

## Python Bridge

The bridge files are:

- `python/bridge_daemon.py`
- `python/scripts/text_analyzer.py`
- `PythonBridgeService`
- `PythonBridgeProperties`

Protocol:

```json
{"id":1,"module":"text_analyzer","function":"analyze","payload":{"content":"hello"}}
```

Response:

```json
{"id":1,"success":true,"data":{"summary":"hello"}}
```

Guardrail: expose owned module/function names only. Do not pass arbitrary Python code strings from HTTP or frontend input.

## Frontend

The frontend uses the Vite version of `shadcn-dashboard-landing-template`.

Core files:

- `src/app/notes/page.tsx`
- `src/lib/notes-api.ts`
- `src/config/routes.tsx`
- `src/components/app-sidebar.tsx`

The `/notes` route is the canonical vertical slice: it loads data from Java, submits text to Java, Java calls Python, and MySQL persists the result.
