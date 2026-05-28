# Development Standard

## General

- Prefer existing project patterns over new abstractions.
- Make one cohesive change per commit.
- Keep generated code and hand-written code clearly separated.
- Store secrets in external config or environment variables; never commit real passwords.
- Add comments only when they explain non-obvious behavior.
- For Java + Python + shadcn apps, treat [demo-webapp-guide.md](demo-webapp-guide.md) as the reference implementation before inventing new structure.

## Java Backend

Default stack:

- Java 11+
- Spring Boot
- MyBatis
- Liquibase
- Maven

Layering:

```text
controller/    HTTP parameters, validation, response wrapper
service/       business logic, transactions, orchestration
mapper/        MyBatis interfaces and XML SQL
entity/        database entities
entity/dto/    request/query objects
entity/vo/     response objects
config/        configuration binding and framework config
common/        Result, PageResult, exceptions, shared utilities
```

Rules:

- Use constructor injection.
- Let `GlobalExceptionHandler` map exceptions; do not catch business exceptions in controllers.
- Use `#{}` in MyBatis SQL. Use `${}` only for whitelisted identifiers.
- Add a new Liquibase changeset for every schema change.
- Keep old changesets immutable.
- Keep `server.servlet.context-path=/api` for demo-derived apps unless the project has a documented reason to differ.

### Java To Python Bridge

When Java needs Python capabilities, use a persistent process-based JSON bridge:

- Java lazily starts a configured Python executable.
- Java passes one JSON request per line on stdin.
- Python returns one JSON response per line on stdout.
- Java reuses the same Python process across calls and restarts it after failure.
- Java selects a safe module and function name, not an arbitrary code string.
- Long-running or untrusted Python work must have a timeout and should run outside request threads in production.

Default template files:

- `PythonBridgeService`
- `PythonBridgeController`
- `python/bridge_daemon.py`
- `python/scripts/example_bridge.py`

## Python Backend

Default stack:

- Python 3.11+
- FastAPI
- Pydantic settings
- pytest

Layering:

```text
app/api/        routers and request/response models
app/core/       settings, logging, security helpers
app/services/   business logic
app/repositories/ persistence or external gateway logic
tests/          pytest tests
```

Rules:

- Keep routers thin.
- Put IO boundaries behind repositories or clients.
- Use typed Pydantic models for public inputs and outputs.
- Add dependency overrides for tests.

## Shadcn React Frontend

Default stack:

- shadcn-dashboard-landing-template
- React 19 + TypeScript
- Vite or Next.js 15
- shadcn/ui v3 + Radix UI
- Tailwind CSS v4
- Zustand
- TanStack Table
- React Hook Form + Zod

Rules:

- Choose exactly one upstream template version per project: `vite-version` or `nextjs-version`.
- Start from the nearest existing template area: dashboard, users, tasks, settings, auth, landing, or errors.
- Keep typed API clients aligned with `api-spec.md`.
- For demo-derived apps, follow the `/notes` vertical slice in [demo-webapp-guide.md](demo-webapp-guide.md): typed API client, route under `src/app/<feature>/`, route registration, and sidebar entry.
- Use TanStack Table for complex admin lists.
- Use React Hook Form and Zod for validated create/edit/search forms.
- Preserve the template theme, layout, sidebar, dark/light mode, and responsive behavior.
- Do not leave permanent mock data in production paths.

## Git And Commits

Use structured commits:

```text
[module] agent-name short summary

Contract:
- changed APIs, DTOs, schemas, or public behavior

Validation:
- commands run and results
```

Small commits reduce integration cost for multi-agent work.
