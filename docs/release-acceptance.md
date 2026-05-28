# Release Acceptance

## Release Gate

A release can ship only when all items below are true:

- requirement changes are reflected in docs
- API and schema contracts are current
- migrations are additive and reviewed
- backend tests pass for touched modules
- frontend build passes for touched UI
- integration scenarios have recorded evidence
- package and deployment commands are documented
- smoke test passes on the target environment

## Acceptance Checklist

```text
Version:
Commit:
Package:
Environment:

Build:
- Backend:
- Frontend:
- Package:

Smoke:
- Health:
- Login:
- Core workflow:
- Logs:

Regression:
- Old workflow 1:
- Old workflow 2:

Open risks:
- 
```

## Rollback

Every deployment document must state:

- previous package path
- stop command
- restore command
- config compatibility notes
- data migration rollback limitation

Database rollback is often not automatic. Prefer forward fixes unless a tested rollback migration exists.
