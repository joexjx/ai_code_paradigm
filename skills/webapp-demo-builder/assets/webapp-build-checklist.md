# Webapp Build Checklist

Use this checklist before handing off a demo-derived Web app.

## Contracts

- [ ] Requirement slice is frozen.
- [ ] API paths, request DTOs, response DTOs, and error cases are documented.
- [ ] Database tables and indexes are documented.
- [ ] Python module/function contracts are documented, if used.
- [ ] Frontend routes and page states are documented.

## Backend

- [ ] `server.servlet.context-path=/api`.
- [ ] Project-specific backend port is configured.
- [ ] Datasource points to the intended local MySQL 8 schema.
- [ ] Liquibase changesets are additive and included by the master changelog.
- [ ] Controller, service, mapper, DTO, and VO layers follow the template structure.
- [ ] CORS allows the active frontend dev origin.

## Java-To-Python

- [ ] Python scripts live under `python/scripts/`.
- [ ] Java uses the persistent JSON Lines bridge.
- [ ] Module/function names are safe and owned.
- [ ] No arbitrary Python code execution is exposed over HTTP.
- [ ] Timeout and bridge restart behavior are configured.

## Frontend

- [ ] Frontend starts from the shadcn dashboard template.
- [ ] API client is typed and isolated under `src/lib/`.
- [ ] Feature page lives under `src/app/<feature>/`.
- [ ] Route and sidebar navigation are registered.
- [ ] Loading, error, empty, submit, and refresh states are implemented.
- [ ] Permanent mock data is removed from API-backed paths.

## Validation

- [ ] Backend compile or tests pass.
- [ ] Liquibase runs against local MySQL.
- [ ] `/api/health` passes.
- [ ] Python-backed API path is exercised, if used.
- [ ] Frontend build passes.
- [ ] Browser smoke flow passes.
- [ ] Evidence records command, scenario, data, result, blocker, and residual risk.
