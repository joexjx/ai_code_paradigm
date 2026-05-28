from fastapi import FastAPI

from app.api.health import router as health_router
from app.api.items import router as items_router
from app.core.config import settings


def create_app() -> FastAPI:
    app = FastAPI(title=settings.app_name)
    app.include_router(health_router, prefix="/api")
    app.include_router(items_router, prefix="/api")
    return app


app = create_app()
