# Python FastAPI Patterns

## Layout

```text
app/api/
app/core/
app/schemas/
app/services/
app/repositories/
tests/
```

## Router

- define HTTP path and response model
- parse request model
- call service
- do not contain business logic

## Service

- enforce business rules
- call repositories or external clients
- return typed schema objects

## Repository Or Client

- isolate DB or external IO
- expose methods that match business language
- make tests replace it easily

## Tests

- service tests use fake repositories
- route tests use `TestClient`
- settings tests override environment variables
