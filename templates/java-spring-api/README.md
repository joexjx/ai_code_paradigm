# Java Spring Boot API Template

Minimal Spring Boot API skeleton for an admin-style Web backend project.

## Layout

```text
server/   Spring Boot API service
```

Pair this backend with the external shadcn frontend template documented in `templates/frontend-shadcn/README.md`.

## Commands

```bash
cd server
mvn test
mvn clean package
```

## Replace

- package `com.example.app`
- database URL in `server/src/main/resources/application.yml`
- module names in controller/service/entity

## Java To Python Bridge

The template includes a persistent process-based Python bridge:

- Java endpoint: `POST /api/python/call`
- Java service: `PythonBridgeService`
- Long-running runner: `server/python/bridge_daemon.py`
- Example script: `server/python/scripts/example_bridge.py`

Request example:

```json
{
  "module": "example_bridge",
  "function": "handle",
  "payload": {
    "name": "agent"
  }
}
```

The bridge lazily starts one configured Python process, sends one JSON request per line on stdin, and reads one JSON response per line from stdout. The same Python process is reused across Java calls for better performance. Configure it in `application.yml`:

```yaml
app:
  python:
    executable: python
    bridge-runner: python/bridge_daemon.py
    scripts-dir: python/scripts
    timeout-seconds: 30
```

Use module/function calls rather than executing arbitrary code strings from HTTP requests. The template serializes calls through one process for simplicity. If a project needs high parallel throughput, extend this pattern into a small Python process pool.
