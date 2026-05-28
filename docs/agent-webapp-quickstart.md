# Agent Webapp Quickstart

Use this playbook when an Agent needs to create a new Web app from the repository demo pattern. The goal is to move quickly from requirement to a working vertical slice without losing contracts, migrations, or validation evidence.

Reference implementation: [demo-webapp-guide.md](demo-webapp-guide.md).

## 1. Intake And Scope

Before coding, produce or update the project requirement notes:

- target users and roles
- first workflow to make runnable
- entities and key fields
- external systems and credentials policy
- Python capabilities, if any
- acceptance criteria and smoke test

Freeze the first vertical slice. Prefer one list/create/detail workflow over many partial screens.

## 2. Copy Or Adapt The Demo Shape

Start from `demo-webapp/` when the target app matches the standard stack:

```text
new-app/
  backend/
  python/
  frontend/
```

Adapt these project-specific values first:

| Value | Where |
|---|---|
| Java package name | `backend/src/main/java/...` |
| backend port | `backend/src/main/resources/application.yml` |
| database schema | datasource URL and local MySQL setup |
| frontend API base | `frontend/.env` or Vite env |
| CORS origin | `app.cors.allowed-origins` |
| feature route | `frontend/src/config/routes.tsx` and sidebar |

Do not copy LakeFlow business logic into a new app unless the requirement explicitly asks for data lake features.

## 3. Define Contracts First

Create or update an API spec before implementation:

| Contract | Minimum content |
|---|---|
| Database | tables, columns, indexes, lifecycle fields |
| API | path, method, request DTO, response DTO, error cases |
| Python | module, function, payload, returned fields, timeout expectations |
| Frontend | route, page state, table/form fields, loading/empty/error states |

Use these contracts to divide Agent ownership.

## 4. Backend Slice

Implement backend in this order:

1. Add Liquibase changeset and include it from the master changelog.
2. Add entity, DTO, VO, mapper interface, mapper XML.
3. Add service logic and transaction boundaries.
4. Add controller endpoint with `Result<T>` response.
5. Add focused tests for service or bridge behavior.

Rules:

- Liquibase changesets are append-only after execution.
- Controllers stay thin; services orchestrate business work.
- MyBatis uses `#{}` for values and only whitelisted `${}` for identifiers.
- The frontend should call domain APIs such as `/notes`, not raw database endpoints.

## 5. Python Capability Slice

Use Python only where it adds value: data science, parsing, ML, specialized libraries, or long-running capabilities.

Implementation order:

1. Add a script under `python/scripts/<capability>.py`.
2. Expose a safe function such as `analyze(payload: dict) -> dict`.
3. Keep return data JSON-serializable.
4. Call it from Java service through `PythonBridgeService`.
5. Add a test or API smoke path that proves Java can reuse the bridge.

Never expose arbitrary Python code execution over HTTP. Use owned module/function names and validate or whitelist capability names for user-facing flows.

## 6. Shadcn Frontend Slice

Use the Vite version of `shadcn-dashboard-landing-template` by default.

Implementation order:

1. Add a typed API client under `frontend/src/lib/<feature>-api.ts`.
2. Add or adapt a route under `frontend/src/app/<feature>/page.tsx`.
3. Register the route and sidebar navigation.
4. Use shadcn components, Lucide icons, TanStack Table for admin grids, and React Hook Form/Zod for validated forms.
5. Implement loading, error, empty, submit, and refresh states.
6. Remove permanent mock data from API-backed production paths.

Keep the template layout, theme, responsive behavior, and dark/light mode intact.

## 7. Validation

Run the smallest useful checks first, then a full smoke:

```powershell
cd backend
mvn test
```

```powershell
cd frontend
npm run build
```

API checks:

```powershell
Invoke-RestMethod http://localhost:<backend-port>/api/health
Invoke-RestMethod http://localhost:<backend-port>/api/<feature>
```

Frontend check:

- open the feature route
- create or update one record
- refresh the list
- confirm persisted values survive reload

Record command, scenario, data, result, blocker, and residual risk.

## 8. Handoff

Before handing off:

- update README or runbook with ports, env vars, and commands
- document created tables and APIs
- list Python modules/functions used by Java
- include test evidence
- call out remaining mock data, missing auth, or production hardening gaps
