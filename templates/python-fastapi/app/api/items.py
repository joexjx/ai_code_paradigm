from fastapi import APIRouter

from app.schemas.item import CreateItemRequest, ItemResponse
from app.services.item_service import ItemService

router = APIRouter(prefix="/items", tags=["items"])
service = ItemService()


@router.get("", response_model=list[ItemResponse])
def list_items() -> list[ItemResponse]:
    return service.list_items()


@router.post("", response_model=ItemResponse)
def create_item(request: CreateItemRequest) -> ItemResponse:
    return service.create_item(request)
