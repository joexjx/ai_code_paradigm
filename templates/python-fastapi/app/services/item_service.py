from app.repositories.item_repository import ItemRepository
from app.schemas.item import CreateItemRequest, ItemResponse


class ItemService:
    def __init__(self, repository: ItemRepository | None = None) -> None:
        self.repository = repository or ItemRepository()

    def list_items(self) -> list[ItemResponse]:
        return self.repository.list_items()

    def create_item(self, request: CreateItemRequest) -> ItemResponse:
        return self.repository.create_item(request.name)
