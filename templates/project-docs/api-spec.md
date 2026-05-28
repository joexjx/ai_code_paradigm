# API Spec

## Conventions

- Base path: `/api`
- Auth: Bearer token unless stated otherwise
- Content-Type: `application/json`

## Response Envelope

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

## Error Shape

```json
{
  "code": 400,
  "message": "validation failed",
  "data": null
}
```

## Endpoints

### List Resource

`GET /api/resources`

Query:

| Name | Type | Required | Notes |
|---|---|---|---|
| page | number | no | starts at 1 |
| size | number | no | default 20 |

Response:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [],
    "total": 0,
    "page": 1,
    "size": 20
  }
}
```

### Create Resource

`POST /api/resources`

Request:

```json
{
  "name": "example"
}
```

Response:

```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```
