---
name: webapp-backend-python
description: Implement or review Python FastAPI backend services for Web applications, API modules, sidecar services, background workers, typed schemas, service/repository layering, settings, tests, and integration with Java and shadcn/React systems. Use for Python backend or service work.
---

# Webapp Backend Python

## Workflow

1. Read the API contract and service responsibility.
2. Define Pydantic request/response models.
3. Implement router, service, repository/client boundaries.
4. Keep external IO behind replaceable clients.
5. Add pytest tests for service logic and FastAPI routes.
6. Run `pytest`.

## Rules

- Keep routers thin.
- Use explicit typing for public inputs and outputs.
- Use Pydantic settings for config and environment variables.
- Do not read secrets from hard-coded constants.
- Add dependency overrides or mock clients in tests.

## References

- Read `references/python-patterns.md` for structure and testing conventions.
- Use `assets/python-module-checklist.md` before handoff.
