# Deploy Guide

## Build

```bash
mvn clean package
pnpm build
pytest
```

## Config

| Key | Required | Notes |
|---|---|---|
|  |  |  |

## Run

```bash
./app.sh start
./app.sh status
./app.sh stop
```

## Smoke

```bash
curl -f http://localhost:8080/api/health
```

## Logs

- console:
- app:
- error:

## Rollback

- Previous artifact:
- Command:
- Config notes:
