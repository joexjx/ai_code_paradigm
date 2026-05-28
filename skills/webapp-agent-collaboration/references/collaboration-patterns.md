# Collaboration Patterns

## Small Team

Use three roles:

- architect: contracts, docs, integration
- backend: API, schema, service
- frontend: UI and API adapter

## Larger Team

Use role split:

- architect
- backend-java
- backend-python
- frontend
- integration
- ops

## Ownership Pattern

Good ownership:

```text
backend-java owns server/src/main/**
frontend owns ui/src/views/** and ui/src/api/**
architect owns docs/** and contracts
```

Weak ownership:

```text
agent A does feature X
agent B fixes whatever breaks
```

## Gate Pattern

Each gate must have:

- entry condition
- exit condition
- owner
- validation evidence

Example:

```text
Gate C: frontend/backend contract integrated
Exit: all new pages call real APIs; npm build passes; API smoke passes
```
