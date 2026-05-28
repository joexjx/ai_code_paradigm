# Deploy Guide

## Environment Requirements

| Item | Requirement |
|---|---|
| OS | Linux x86_64 |
| Runtime | JDK 11+ / Python 3.11+ / Node only for build |
| Database |  |
| Memory |  |

## Build

```bash
# Java backend
mvn clean package

# Python service
pytest

# shadcn frontend
pnpm build
```

## Configuration

Use external config files or environment variables.

Never commit real secrets.

| Key | Required | Example |
|---|---|---|
| DB_URL | yes | jdbc:mysql://host:3306/app |
| JWT_SECRET | yes | ${JWT_SECRET} |

## Start And Stop

```bash
./app.sh start
./app.sh status
./app.sh stop
```

## Smoke Test

```bash
curl -f http://localhost:8080/api/health
```

## Logs

| Log | Path |
|---|---|
| console | logs/console.log |
| app | logs/app.log |
| error | logs/error.log |

## Rollback

1. Stop current service.
2. Restore previous package.
3. Restore compatible config.
4. Start service.
5. Run smoke test.
