---
name: webapp-deploy-ops
description: Package, deploy, operate, and troubleshoot Web backend/admin systems, including Java JARs, Python services, shadcn/React frontend assets, external configuration, start/stop scripts, logs, smoke tests, rollback, and deployment documentation. Use for release and ops work.
---

# Webapp Deploy Ops

## Workflow

1. Identify package artifacts and runtime dependencies.
2. Externalize config and secrets.
3. Define build, start, stop, status, log, and rollback commands.
4. Run deployment smoke tests.
5. Record environment, version, package path, config differences, and residual risks.

## Rules

- Config files use placeholders for secrets.
- Deployment docs must show log paths and smoke commands.
- Rollback must name the previous artifact and config compatibility notes.
- Startup scripts should fail fast when required runtime or config is missing.

## References

- Read `references/deploy-checklist.md` before release.
- Use `assets/deploy-guide.md` and `assets/release-acceptance.md` for project docs.
