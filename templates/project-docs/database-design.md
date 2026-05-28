# Database Design

## Rules

- Table names use lowercase snake_case.
- Every table has `id BIGINT` or equivalent primary key.
- Every business table has `created_at`.
- Tables that are updated have `updated_at`.
- Store JSON as JSON type when supported, otherwise TEXT with validation.
- Schema changes are versioned by migrations.
- Do not edit migrations that have been executed in any shared environment.

## Tables

### example_item

| Field | Type | Required | Default | Notes |
|---|---|---|---|---|
| id | BIGINT | yes | auto | primary key |
| name | VARCHAR(128) | yes |  | display name |
| status | VARCHAR(32) | yes | ACTIVE | enum |
| created_at | DATETIME | yes | current | created time |
| updated_at | DATETIME | no | current | update time |

## Migration Index

| Version | File | Purpose |
|---|---|---|
| 001 | 001-create-example-item.xml | initial sample table |
