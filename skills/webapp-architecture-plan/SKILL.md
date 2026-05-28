---
name: webapp-architecture-plan
description: Design architecture and contracts for Web backend/admin systems using Java Spring Boot, Python FastAPI, shadcn/React frontends, databases, background jobs, external services, or multi-agent implementation. Use when Codex needs module boundaries, API specs, schema strategy, risks, and implementation gates before coding.
---

# Webapp Architecture Plan

## Workflow

1. Read the requirements and any existing codebase facts.
2. Choose the smallest architecture that satisfies the workflows.
3. Define module boundaries, API contracts, database ownership, frontend routes, and async job lifecycle.
4. Identify risks that need early validation.
5. Split the work into implementation gates.

## Output Contract

Produce:

- architecture summary
- module table
- API contract changes or a pointer to `api-spec.md`
- database/migration plan
- frontend route/page map
- async/task model when relevant
- risk and gate checklist

## References

- Read `references/architecture-checklist.md` before writing the plan.
- Use `assets/architecture.md` and `assets/api-spec.md` when creating project files.
