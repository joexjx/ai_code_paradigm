from app.schemas.item import ItemResponse


class ItemRepository:
    def __init__(self) -> None:
        self._items: list[ItemResponse] = []
        self._next_id = 1

    def list_items(self) -> list[ItemResponse]:
        return list(self._items)

    def create_item(self, name: str) -> ItemResponse:
        item = ItemResponse(id=self._next_id, name=name, status="ACTIVE")
        self._next_id += 1
        self._items.append(item)
        return item
