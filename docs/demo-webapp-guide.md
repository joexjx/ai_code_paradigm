# Demo Webapp Guide

`demo-webapp/` is the runnable reference implementation for this repository. It shows the standard Web app shape using Java Spring Boot, Liquibase, local MySQL 8, a persistent Java-to-Python bridge, and the shadcn dashboard frontend template.

Use it as the first concrete example when an Agent needs to build a similar admin app or backend service.

## Architecture

```text
demo-webapp/
  backend/    Spring Boot API, MyBatis, Liquibase, Java-to-Python bridge
  python/     Persistent JSON Lines bridge daemon and owned Python scripts
  frontend/   shadcn-dashboard-landing-template Vite frontend
```

Runtime conventions:

| Part | Convention |
|---|---|
| Java backend | `backend/`, Spring Boot, `server.servlet.context-path=/api` |
| Backend port | `18088` in the demo; choose a project-specific port for new apps |
| Database | local MySQL 8, database `demo_webapp` |
| Migrations | Liquibase only; add new changesets under `backend/src/main/resources/db/changelog/changes/` |
| Python bridge | `python/bridge_daemon.py` plus callable scripts under `python/scripts/` |
| Frontend | `frontend/`, Vite version of `shadcn-dashboard-landing-template` |
| Demo page | `http://127.0.0.1:5174/notes` |

## Backend

Important files:

| File | Purpose |
|---|---|
| [../demo-webapp/backend/src/main/resources/application.yml](../demo-webapp/backend/src/main/resources/application.yml) | port, context path, datasource, Liquibase, CORS, Python bridge config |
| [../demo-webapp/backend/src/main/resources/db/changelog/db.changelog-master.xml](../demo-webapp/backend/src/main/resources/db/changelog/db.changelog-master.xml) | Liquibase master changelog |
| [../demo-webapp/backend/src/main/resources/db/changelog/changes/002-create-demo-note.xml](../demo-webapp/backend/src/main/resources/db/changelog/changes/002-create-demo-note.xml) | demo note table migration |
| [../demo-webapp/backend/src/main/java/com/example/app/controller/DemoNoteController.java](../demo-webapp/backend/src/main/java/com/example/app/controller/DemoNoteController.java) | `GET /api/notes`, `POST /api/notes` |
| [../demo-webapp/backend/src/main/java/com/example/app/controller/PythonBridgeController.java](../demo-webapp/backend/src/main/java/com/example/app/controller/PythonBridgeController.java) | `POST /api/python/call` bridge endpoint |
| [../demo-webapp/backend/src/main/java/com/example/app/service/PythonBridgeService.java](../demo-webapp/backend/src/main/java/com/example/app/service/PythonBridgeService.java) | persistent Python process lifecycle and JSON Lines protocol |

Public demo endpoints:

| Method | Path | Purpose |
|---|---|---|
| `GET` | `/api/health` | backend smoke check |
| `GET` | `/api/notes` | list persisted note analysis results |
| `POST` | `/api/notes` | analyze text through Python and persist the result |
| `POST` | `/api/python/call` | generic internal bridge call endpoint |

Do not expose arbitrary Python code execution. The bridge accepts module and function names, but those must map to owned files in `python/scripts/` and safe functions. Production apps should usually hide the generic bridge endpoint behind service-only usage or replace it with domain-specific Java APIs.

## Liquibase

Liquibase is the only schema mutation path.

Rules:

- Add a new changeset for each schema change.
- Do not modify a changeset that may have already run.
- Keep table, index, and column names aligned with Java entity and MyBatis mapper fields.
- Validate migrations by starting the backend against a clean or known local MySQL schema.

The demo table is created by `002-create-demo-note.xml`, included from the master changelog.

## Java-To-Python Bridge

The bridge is process-based and persistent:

1. Java lazily starts `python bridge_daemon.py <scripts_dir>`.
2. Java writes one JSON request per line to the Python process stdin.
3. Python imports the requested module from `python/scripts/` and calls the requested function.
4. Python writes one JSON response per line to stdout.
5. Java reuses the process for later calls and restarts it after failure or timeout.

Request shape:

```json
{
  "id": 1,
  "module": "text_analyzer",
  "function": "analyze",
  "payload": {
    "title": "AI agent delivery note",
    "content": "Text to analyze"
  }
}
```

Response shape:

```json
{
  "id": 1,
  "success": true,
  "data": {
    "summary": "Text to analyze",
    "tone": "positive"
  }
}
```

Bridge guardrails:

- Use safe module/function identifiers, not raw code strings.
- Keep stdout reserved for protocol responses; Python script prints are redirected to stderr.
- Set timeouts and restart on failed calls.
- Run long or untrusted workloads outside request threads in production.

## Python

Important files:

| File | Purpose |
|---|---|
| [../demo-webapp/python/bridge_daemon.py](../demo-webapp/python/bridge_daemon.py) | bridge process entrypoint |
| [../demo-webapp/python/scripts/text_analyzer.py](../demo-webapp/python/scripts/text_analyzer.py) | demo callable capability |

Each callable script should expose small, typed functions that accept one payload dict and return JSON-serializable data.

## Frontend

Important files:

| File | Purpose |
|---|---|
| [../demo-webapp/frontend/src/app/notes/page.tsx](../demo-webapp/frontend/src/app/notes/page.tsx) | API-backed notes page |
| [../demo-webapp/frontend/src/lib/notes-api.ts](../demo-webapp/frontend/src/lib/notes-api.ts) | typed API client |
| [../demo-webapp/frontend/src/config/routes.tsx](../demo-webapp/frontend/src/config/routes.tsx) | route registration |
| [../demo-webapp/frontend/src/components/app-sidebar.tsx](../demo-webapp/frontend/src/components/app-sidebar.tsx) | sidebar navigation |

The `/notes` page is the canonical demo flow: shadcn UI submits text to Java, Java calls Python, MySQL persists the result, and the frontend reloads the saved data.

For new apps, keep API access in typed clients under `src/lib/` and feature pages under `src/app/<feature>/`.

## Run Commands

Backend:

```powershell
cd D:\code6\ai_code_paradigm\demo-webapp\backend
$env:LOCAL_MYSQL_ROOT_PASSWORD = "<local password if needed>"
mvn spring-boot:run
```

Frontend:

```powershell
cd D:\code6\ai_code_paradigm\demo-webapp\frontend
npm install
$env:VITE_API_BASE = "http://localhost:18088/api"
npm run dev -- --host 127.0.0.1 --port 5174
```

Health and feature checks:

```powershell
Invoke-RestMethod http://localhost:18088/api/health
Invoke-RestMethod http://localhost:18088/api/notes
```

Open the frontend at `http://127.0.0.1:5174/notes`.

## Verification Flow

Use this order when validating a demo-derived app:

1. Confirm local MySQL 8 is running and the target schema exists.
2. Run backend compile/tests.
3. Start backend and verify `/api/health`.
4. Confirm Liquibase created or updated tables.
5. Exercise the Python-backed API path.
6. Run frontend build.
7. Open the feature page and complete one create/list workflow.

Record evidence using the standard format in [testing-ops-standard.md](testing-ops-standard.md).

## Troubleshooting

| Symptom | Likely cause | Check |
|---|---|---|
| CORS error in browser | frontend origin not in `app.cors.allowed-origins` | update `application.yml` for the dev port |
| Liquibase fails at startup | invalid changelog path, malformed XML, or duplicate changeset | inspect backend startup logs and changelog include paths |
| Python call times out | script hung or bridge process died | check Java error and Python stderr |
| Frontend cannot load notes | `VITE_API_BASE` missing or backend not running | verify `notes-api.ts` base URL and `/api/health` |
| MySQL connection fails | local MySQL not running or password env missing | verify `LOCAL_MYSQL_ROOT_PASSWORD` and schema name |
