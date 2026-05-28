# Architecture Checklist

## Required Decisions

- frontend framework and route strategy
- backend stack and module boundaries
- database and migration tool
- auth and permission model
- response envelope and error shape
- async task lifecycle, if any
- external service clients and retry policy
- config and secret strategy
- deployment artifact shape

## API Contract

For each endpoint define:

- method and path
- auth requirement
- request body or query
- response data
- status or business error behavior
- frontend page consuming it

## Database

- table names and ownership
- indexes for search pages
- migration order
- compatibility defaults for existing data
- immutable migration policy

## Gate Design

Define gates around integration risk:

- API contract ready
- schema and backend compile
- frontend calls real API
- external service workflow passes
- package and smoke pass
