# Collaboration Contract

## Branches

- Main integration branch:
- Feature branches:

## Commit Format

```text
[module] agent-name summary

Contract:
- APIs, DTOs, DB fields, or config changed

Validation:
- command and result
```

## Gate Policy

No gate passes without:

- updated docs
- validation command
- scenario result
- known blockers documented

## Conflict Policy

- Do not revert another agent's work without explicit approval.
- Prefer compatibility changes over breaking contract changes.
- If an API field changes, update backend, frontend, and `api-spec.md` together.
- If a migration is wrong after execution, add a new migration.
