# Intake Checklist

## Discovery

- What problem does the system solve?
- Who uses it daily?
- Which roles need different permissions?
- What are the top three workflows?
- Which existing systems provide or consume data?
- What actions are approval-based?
- What needs audit logs or traceability?
- Which fields are searchable, sortable, or exportable?
- Which workflows are async or long running?
- What does "done" mean for each workflow?

## Scope Control

Classify every request:

- v1 required
- v1 optional
- future version
- explicitly out of scope

## Acceptance Criteria

Write criteria as:

```text
Given <state>
When <action>
Then <observable result>
```

## Output Quality

A requirement is ready for architecture only when an implementer can name:

- pages
- APIs
- data objects
- roles
- validations
- external dependencies
- tests
