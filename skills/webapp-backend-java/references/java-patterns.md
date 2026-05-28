# Java Backend Patterns

## Package Layout

```text
controller/
service/
mapper/
entity/
entity/dto/
entity/vo/
config/
common/
security/
```

## Implementation Order

1. migration
2. entity
3. mapper interface and XML
4. DTO/query and VO
5. service
6. controller
7. tests

## Controller

- validate input
- call service
- return `Result`
- avoid business logic

## Service

- own business rules
- own transactions
- throw business exceptions
- call mapper/repository

## Migration

- one purpose per changeset
- add include to master changelog
- never rewrite executed changesets

## Tests

- mock mappers for service tests
- use MockMvc for important HTTP contracts
- test validation and failure paths

## Java To Python Bridge

Use a persistent process bridge when Java must call Python:

- configure Python executable, runner path, scripts directory, and timeout
- pass one JSON request/response per line through stdin/stdout
- reuse the Python process across calls for better performance
- restart the Python process after timeout or protocol failure
- allow only safe module and function names
- keep Python scripts in an owned scripts directory
- return structured success/error data
- do not expose arbitrary code execution over HTTP

Template classes:

- `config/PythonBridgeProperties.java`
- `service/PythonBridgeService.java`
- `controller/PythonBridgeController.java`
- `python/bridge_daemon.py`
