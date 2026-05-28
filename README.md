# AI Code Paradigm

Reusable assets for AI-agent assisted Web backend projects.

This repository turns the LakeFlow project experience into a general project pattern:

- process standards for requirement, architecture, collaboration, testing, and operations
- minimal Java/Spring Boot, Python/FastAPI, and shadcn/React frontend templates
- Codex Skills for staged project work
- Claude and generic agent prompts for multi-agent development

## Repository Map

```text
docs/                 Process standards and checklists
templates/            Project document, agent workspace, and code skeleton templates
skills/               Codex Skill source folders
claude/               CLAUDE.md and role prompt templates
scripts/              Local install and validation helpers
demo-webapp/          Runnable Java + Python + shadcn reference app
```

## First Use

1. Copy the relevant template folders into a new project.
2. Fill `templates/project-docs/requirements.md` before coding.
3. Use `templates/agent-workspace/TEAM.md` to assign ownership and gates.
4. Install Codex Skills when needed:

```powershell
.\scripts\install-skills.ps1
```

5. Validate the repository assets:

```powershell
.\scripts\validate-assets.ps1
```

## Demo-Guided Development

For fastest startup on similar Web apps, use [demo-webapp/](demo-webapp/) as the runnable reference implementation.

- Read [docs/demo-webapp-guide.md](docs/demo-webapp-guide.md) for ports, database, Liquibase, Java APIs, Python bridge, frontend structure, and verification flow.
- Read [docs/agent-webapp-quickstart.md](docs/agent-webapp-quickstart.md) for the Agent playbook to adapt the demo into a new app.
- Use the `webapp-demo-builder` Skill when asking Codex to build from the demo-derived Java + Python + shadcn pattern.

## Core Principle

AI agents move faster when the project has clear contracts: API shape, schema changes, file ownership, test gates, and deployment expectations. This repository makes those contracts explicit before the agents start generating large code changes.
