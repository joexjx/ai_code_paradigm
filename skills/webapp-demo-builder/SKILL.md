---
name: webapp-demo-builder
description: "Build or adapt demo-derived Web apps using this repository's demo-webapp pattern: Java Spring Boot backend, MyBatis, Liquibase, local MySQL 8, persistent Java-to-Python JSON Lines bridge, and shadcn-dashboard-landing-template frontend. Use when the user asks to build a Web app, demo app, admin app, backend-plus-frontend prototype, or asks in Chinese to reference demo-webapp for fast development with the Java + Python + shadcn pattern."
---

# Webapp Demo Builder

## Overview

Use `demo-webapp/` as the canonical runnable example for new full-stack admin apps. Build one validated vertical slice at a time: schema, Java API, optional Python capability, shadcn frontend page, and smoke evidence.

## Workflow

1. Read the user requirement and identify the first runnable workflow, target entity, Python capability needs, and acceptance criteria.
2. Inspect `demo-webapp/` and the target project. Load `references/demo-architecture.md` if you need the file map.
3. Pin contracts before coding: database schema, API paths/DTOs, Python module/function payloads, frontend route and page states.
4. Copy or adapt the demo shape:
   - `backend/` Spring Boot app with `server.servlet.context-path=/api`.
   - local MySQL 8 schema managed only by Liquibase changesets.
   - `python/bridge_daemon.py` and owned scripts under `python/scripts/`.
   - `frontend/` from the Vite shadcn dashboard template by default.
5. Implement the backend slice first, then Python capability, then typed frontend API client and page.
6. Run validation and record evidence. Use `assets/webapp-build-checklist.md` before handoff.

## Guardrails

- Do not expose arbitrary Python code execution over HTTP. Map user actions to owned module/function names and validate or whitelist them.
- Add Liquibase changesets only; do not modify changesets that may have already run.
- Keep frontend API calls in typed clients under `src/lib/`.
- Keep API-backed shadcn pages free of permanent mock data.
- Align CORS origins, backend port, frontend API base URL, and local MySQL schema before browser testing.
- Do not restart an existing running demo service unless the user asks for runtime changes.

## References

- Read `references/demo-architecture.md` for the demo file map, endpoints, database, Python bridge, and frontend structure.
- Read `references/implementation-playbook.md` for the exact build sequence and validation commands.
- Use `assets/webapp-build-checklist.md` as the handoff checklist.

## Minimum Validation

Run the relevant checks for the app being built:

```powershell
cd backend
mvn test
```

```powershell
cd frontend
npm run build
```

Then smoke `/api/health`, one feature API, and the browser route for the feature.
