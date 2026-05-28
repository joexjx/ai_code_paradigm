from app.schemas.item import CreateItemRequest
from app.services.item_service import ItemService


def test_create_item() -> None:
    service = ItemService()
    item = service.create_item(CreateItemRequest(name="demo"))
    assert item.id == 1
    assert item.name == "demo"
    assert item.status == "ACTIVE"
    assert service.list_items() == [item]
