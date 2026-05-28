# Project Agent Guide

Use this file as the first document an AI coding agent reads in a new Web backend project.

## Project Pattern

This project follows the AI Code Paradigm Web backend pattern:

- requirements before implementation
- explicit API and DB contracts
- small verifiable commits
- multi-agent ownership
- gate-based integration
- deployment evidence

## Required Reading

Before coding, read:

1. `docs/requirements.md`
2. `docs/architecture.md`
3. `docs/api-spec.md`
4. `TEAM.md`
5. your `WORKLOG.md`

## Engineering Rules

- Keep controllers/routers thin.
- Put business logic in services.
- Keep persistence and external systems behind mapper/repository/client layers.
- Add migrations for schema changes; never edit executed migrations.
- Update API docs in the same change as public contract changes.
- Run the smallest meaningful validation before handoff.

## Collaboration Rules

- Respect file ownership in `TEAM.md`.
- Mark blockers in `WORKLOG.md` with `[BLOCKED]`.
- Do not revert user or other-agent changes.
- Commit coherent slices with validation notes.

## Validation Evidence

Record:

```text
Command:
Scenario:
Data:
Result:
Blocker:
```
