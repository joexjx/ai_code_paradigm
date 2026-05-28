---
name: webapp-agent-collaboration
description: Plan multi-agent collaboration for Web backend projects, including AI agent roles, file ownership, worklogs, gate-based integration, commit protocol, conflict rules, and handoff checklists. Use when several agents or threads will build Java/Python/shadcn React backend and frontend work in parallel.
---

# Webapp Agent Collaboration

## Workflow

1. Read the architecture plan and current repository layout.
2. Assign roles only where parallel work is useful.
3. Give each role explicit owned paths and shared files that require coordination.
4. Define integration gates with measurable exit criteria.
5. Create or update `TEAM.md`, `progress.md`, `collaboration.md`, and per-agent `WORKLOG.md` files.

## Rules

- Prefer path ownership over broad responsibility statements.
- Do not let two agents make large changes in the same files at the same time.
- Require API and DB contract updates in the same change as implementation.
- Every gate needs evidence: command, scenario, data, result, blocker.

## References

- Read `references/collaboration-patterns.md` for role and gate patterns.
- Use files in `assets/` as workspace templates.
