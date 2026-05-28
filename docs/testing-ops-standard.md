# Testing And Operations Standard

## Test Layers

| Layer | Goal | Typical tools |
|---|---|---|
| unit | local logic and validation | JUnit, Mockito, pytest |
| controller/API | HTTP contract and error shape | MockMvc, TestClient, curl |
| frontend build | syntax, imports, bundle health | `pnpm build` |
| integration | real external systems and data flow | environment scripts, API calls |
| smoke | deployed package is usable | login, health, core workflow |
| regression | old features still work | scenario checklist |

## Evidence Format

Every test result should record:

```text
Scenario:
Command:
Data:
Result:
Blocker:
Residual risk:
```

This format is intentionally simple so agents can append results quickly.

## Backend Test Expectations

Java:

- utility and converter logic: pure unit tests
- service logic: mock mapper/repository dependencies
- controller contract: MockMvc for important endpoints
- SQL/migration: integration test when the query is complex

Python:

- services: pure pytest tests
- API routers: FastAPI `TestClient`
- external clients: mocked responses
- settings: explicit environment override tests

## Frontend Test Expectations

For the first template version, require:

- `pnpm build`
- route smoke check
- API adapter field review against `api-spec.md`
- manual or browser verification for core flows

Add component/e2e tests only when the application has stable workflows.

## Operations Checklist

Before release:

- package artifact is reproducible
- config file contains placeholders, not secrets
- start/stop/status commands work
- logs are split by console/application/error where practical
- smoke test includes authentication and one core workflow
- rollback command and previous artifact location are known

## Incident Notes

When troubleshooting, record:

- exact timestamp and environment
- deployed version
- config differences
- failing command or API
- relevant logs
- mitigation applied
- follow-up fix
