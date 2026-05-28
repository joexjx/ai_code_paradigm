from pydantic import BaseModel, Field


class CreateItemRequest(BaseModel):
    name: str = Field(min_length=1, max_length=128)


class ItemResponse(BaseModel):
    id: int
    name: str
    status: str
