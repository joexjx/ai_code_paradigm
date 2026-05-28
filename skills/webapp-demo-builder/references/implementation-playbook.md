# Implementation Playbook

Use this sequence when building a new app from `demo-webapp`.

## 1. Inspect And Pin The Slice

Collect:

- project name and target route
- first entity and fields
- API paths and DTOs
- Python capability, if any
- backend port, frontend port, database schema
- local MySQL credential source

Pick one runnable workflow, usually list plus create.

## 2. Copy The Shape

Use `demo-webapp/` as the reference shape:

```text
backend/
python/
frontend/
```

Update package names, database schema, ports, CORS origins, feature route names, and visible labels.

Avoid large refactors during the first slice. Make the demo-derived app run, then improve.

## 3. Build Backend Contract First

Add or update:

- `api-spec.md` or project equivalent
- Liquibase changeset
- Java DTO and VO classes
- MyBatis mapper interface and XML
- service and controller

Keep `server.servlet.context-path=/api`. Use a project-specific `server.port`.

## 4. Add Python Capability

Only add Python when the feature needs it.

Steps:

1. Add `python/scripts/<capability>.py`.
2. Expose a safe function, usually `handle` or a domain verb.
3. Return JSON-serializable data.
4. Call it from Java service through `PythonBridgeService`.
5. Validate timeout and failure behavior.

Do not expose raw code execution. If user input chooses a capability, map user-facing options to an internal allowlist of module/function pairs.

## 5. Build Frontend Slice

Steps:

1. Add `src/lib/<feature>-api.ts` with typed DTOs and `Result<T>` parsing.
2. Add `src/app/<feature>/page.tsx`.
3. Register route and sidebar entry.
4. Use shadcn/ui components and Lucide icons already in the template.
5. Include loading, error, empty, submit, and refresh states.
6. Keep API-backed pages free of permanent mock data.

## 6. Validate

Recommended commands:

```powershell
cd backend
mvn test
```

```powershell
cd frontend
npm run build
```

Smoke checks:

```powershell
Invoke-RestMethod http://localhost:<backend-port>/api/health
Invoke-RestMethod http://localhost:<backend-port>/api/<feature>
```

Browser verification:

- open the feature page
- create a record
- refresh
- confirm persisted values

## 7. Handoff

Record:

- changed files and ownership
- database changesets
- API endpoints
- Python modules/functions
- commands run and results
- known gaps

Use `assets/webapp-build-checklist.md` as the final handoff checklist.
