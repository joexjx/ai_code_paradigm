# Agent Team

## Roles

| Agent | Role | Owns | Must not edit without coordination |
|---|---|---|---|
| architect | architecture/contracts/gates | docs, api-spec, integration decisions | large business code changes |
| backend-java | Java backend | server/src/main, server/src/test | frontend pages |
| backend-python | Python service | services/python, tests | Java internals |
| frontend | shadcn/React UI | frontend app routes, components, API clients | backend implementation |
| integration | contract checks/regression | test docs, small fixes | ownership-heavy refactors |
| ops | package/deploy/logs | deploy scripts, config docs | business logic |

## Start Protocol

Before work:

1. Pull or inspect the latest branch state.
2. Read `progress.md`.
3. Read this `TEAM.md`.
4. Read your `WORKLOG.md`.
5. Check recent commits that touch your owned files.

## Completion Protocol

Before handoff:

1. Run the smallest meaningful validation command.
2. Update `WORKLOG.md`.
3. Update `api-spec.md` if any public contract changed.
4. Commit a small coherent change.
5. Record blockers in `progress.md`.

## Shared Files

Coordinate before editing:

- root build files
- global config files
- security config
- migration master/index files
- route definitions
- generated API contracts
