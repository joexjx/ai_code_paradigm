# Multi-Agent Collaboration Process

## Roles

Typical roles:

| Role | Responsibility |
|---|---|
| architect | architecture, contracts, risk, integration gates |
| backend-java | Java API, migrations, services |
| backend-python | FastAPI services or workers |
| frontend | shadcn/React UI and API adapters |
| integration | frontend/backend contract checks and regression |
| ops | package, deploy, config, logs, rollback |

Use fewer roles for small projects. Ownership still matters even with one agent.

## Required Files

Each project should have:

- `TEAM.md`: roles, ownership, shared files, gate definitions
- `progress.md`: current state, next gate, open blockers
- `api-spec.md`: frontend/backend contract
- `WORKLOG.md`: per-agent notes and validation evidence

## Ownership

Assign owned areas by path.

Example:

```text
backend-java owns server/src/main/java/** and server/src/main/resources/mapper/**
frontend owns ui/src/views/** and ui/src/api/**
architect owns docs/**, api-spec.md, and integration decisions
```

Shared files require explicit coordination:

- root build files
- global configuration
- security configuration
- master migration index
- route definitions

## Gate Model

Use gates to integrate parallel work.

Example gates:

- Gate A: requirements, API spec, and DB schema accepted
- Gate B: backend endpoints compile and pass unit tests
- Gate C: frontend pages call real APIs
- Gate D: async/task path runs in integration environment
- Gate E: package, deploy, smoke test, and rollback verified

No gate passes without evidence: commands, scenario, data, result.

## Conflict Rules

- Never revert another agent's changes without explicit instruction.
- Fetch and inspect recent commits before large edits.
- Prefer additive migrations and compatibility fields.
- If a shared contract changes, update `api-spec.md` in the same commit.
- If a blocker appears, mark it in `WORKLOG.md` with `[BLOCKED]` and the needed decision.
