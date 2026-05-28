---
name: webapp-test-integration
description: Design and execute verification for Web backend projects, including Java unit tests, Python pytest, shadcn/React build checks, API contract tests, integration scenarios, regression evidence, gate validation, and release test reports. Use when planning or running tests.
---

# Webapp Test Integration

## Workflow

1. Read the requirement, architecture, and API spec.
2. Build a layered test plan: unit, API, frontend build, integration, smoke, regression.
3. Prioritize scenarios that validate contracts and external systems.
4. Run the smallest meaningful commands for the touched change.
5. Record evidence using the standard format.

## Evidence Format

```text
Scenario:
Command:
Data:
Result:
Blocker:
Residual risk:
```

## References

- Read `references/test-matrix.md` for test coverage expectations.
- Use `assets/integration-test-result.md` for reports.
