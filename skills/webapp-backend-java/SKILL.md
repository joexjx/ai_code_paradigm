---
name: webapp-backend-java
description: Implement or review Java Spring Boot Web backend modules for admin systems, including controllers, services, MyBatis mappers, DTO/VO objects, Liquibase migrations, unified responses, validation, tests, and compatibility with shadcn/React frontends. Use for Java backend feature work.
---

# Webapp Backend Java

## Workflow

1. Read `api-spec.md`, database design, and existing package conventions.
2. Add schema changes first with a new Liquibase changeset.
3. Implement entity, DTO/query, VO, mapper/XML, service, and controller in that order.
4. Keep controllers thin and services responsible for business rules.
5. Add focused tests for service logic and important controller contracts.
6. Run `mvn test` for touched tests or `mvn clean compile` when a full test run is not practical.

## Rules

- Use constructor injection.
- Return the project response envelope consistently.
- Throw business exceptions from service code; let global exception handling map them.
- Never edit migrations that may have already run.
- Use `#{}` SQL parameters; only use dynamic identifiers through whitelists.

## References

- Read `references/java-patterns.md` for package and code conventions.
- Use `assets/java-module-checklist.md` before handoff.
