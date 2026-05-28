# Architecture Plan

## 1. System Context

```text
Frontend -> Backend API -> Database
                    -> External service
                    -> Background worker
```

## 2. Technology Stack

| Layer | Choice | Notes |
|---|---|---|
| frontend | shadcn-dashboard-landing-template | Choose Vite or Next.js |
| Java backend | Spring Boot + MyBatis + Liquibase |  |
| Python backend | FastAPI |  |
| database |  |  |
| deployment |  |  |

## 3. Modules

| Module | Responsibility | Owner |
|---|---|---|
|  |  |  |

## 4. Data Model

| Table | Purpose | Key fields |
|---|---|---|
|  |  |  |

Migration rules:

- never edit migrations that may have run
- use additive changesets
- document compatibility defaults

## 5. API Contract

The authoritative API contract lives in `api-spec.md`.

Response envelope:

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

## 6. Background Jobs

| Job | Trigger | Status model | Retry/abort |
|---|---|---|---|
|  |  |  |  |

## 7. Risks

| Risk | Impact | Mitigation | Gate |
|---|---|---|---|
|  |  |  |  |
