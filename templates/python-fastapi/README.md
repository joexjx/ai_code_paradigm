# Python FastAPI Template

Minimal service skeleton for API modules, workers, or sidecar services.

## Commands

```bash
python -m venv .venv
.\.venv\Scripts\activate
pip install -e ".[dev]"
pytest
uvicorn app.main:app --reload
```

## Layout

```text
app/api/           routers
app/core/          settings and shared infrastructure
app/services/      business logic
app/repositories/  persistence or external clients
tests/             pytest tests
```
