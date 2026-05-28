# Web Backend AI-Agent Methodology

## Six Phases

When the requested system matches the standard Java + Python + shadcn Web app shape, use [demo-webapp-guide.md](demo-webapp-guide.md) as the reference implementation and [agent-webapp-quickstart.md](agent-webapp-quickstart.md) as the Agent execution playbook.

### 1. Requirement Intake

Convert raw ideas into a bounded requirement document before implementation.

Required outputs:

- goal and target users
- in-scope and out-of-scope features
- roles and permissions
- core workflows
- acceptance criteria
- known external systems and credentials policy

Do not start coding while workflow, role, or data ownership is still ambiguous.

### 2. Architecture And Contracts

Freeze the first version of the architecture contract.

Required outputs:

- module boundaries
- API paths, request fields, response fields, and error shape
- database entities and migration strategy
- frontend route and page map
- task/job lifecycle if async execution exists
- risk list and validation gates

The API spec is the handoff point between frontend and backend agents.

### 3. Agent Collaboration

Assign work by ownership, not by vibes.

Required outputs:

- agent roles
- owned file ranges
- shared files requiring coordination
- integration gates
- worklog format
- commit message contract

Every agent must read `TEAM.md`, `progress.md`, and its own `WORKLOG.md` before changing files.

### 4. Development

Implement in small, independently verifiable slices.

Recommended slice order:

1. schema and config
2. backend entities, mapper/repository, service, controller
3. optional Java-to-Python capability through the persistent bridge
4. frontend API wrapper and pages
5. async/task execution
6. integration fixes

Each slice should have a focused test or build command and a commit.

### 5. Verification

Verification is part of the feature, not a cleanup pass.

For each feature record:

- command
- scenario
- input data
- result
- blocker or residual risk

Use unit tests for local logic, API tests for contracts, and integration tests for external systems.

### 6. Deploy And Operate

Deployment assets must be owned and tested like code.

Required outputs:

- package command
- config file layout
- environment variables and secret placeholders
- start/stop/status commands
- log locations
- rollback method
- smoke test checklist

## LakeFlow Lessons Abstracted

- Keep requirements and technical plan in versioned docs.
- Use Liquibase or equivalent migrations; never edit migrations that may have run.
- Let frontend and backend meet at an explicit API spec.
- Split multi-agent work by file ownership and integration gates.
- Record test results as evidence, not as a vague status.
- Treat deployment scripts and config precedence as first-class architecture.
- Keep a runnable demo-derived vertical slice available so future Agents can copy, adapt, and verify the pattern quickly.
