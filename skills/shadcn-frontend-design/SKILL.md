---
name: shadcn-frontend-design
description: Design prototypes and frontend UX specifications using the shadcn-dashboard-landing-template, shadcn/ui, Tailwind CSS v4, dashboard pages, landing sections, auth pages, data tables, forms, charts, and theme customization. Use before implementation to turn product requirements into shadcn-compatible page maps, component choices, layouts, interaction states, and design acceptance criteria.
---

# Shadcn Frontend Design

## Purpose

Use this skill during prototype and UX design, before coding. The output should be a design specification that an implementation agent can build in the shadcn dashboard template without re-deciding layout, components, or interaction states.

## Workflow

1. Read the product requirement, user roles, workflows, and any brand constraints.
2. Choose the baseline surface from the template:
   - landing page for product intro, signup, pricing, FAQ, contact, or marketing prototypes
   - dashboard for metrics and operational overviews
   - users/tasks for list, filter, action, approval, and CRUD workflows
   - settings for configuration and profile forms
   - auth for login, signup, forgot password, and access states
3. Produce a page map with route, audience, primary task, and data dependencies.
4. Specify shadcn/ui component choices, table/form behavior, empty/loading/error states, and responsive behavior.
5. Define theme direction using existing template themes and CSS variables.
6. Write acceptance criteria that frontend implementation can verify.

## Rules

- Design the actual product screen, not a marketing explanation of the screen.
- Prefer existing template sections and shadcn/ui components before inventing custom UI.
- Keep operational dashboards dense, scannable, and action-oriented.
- Use cards for repeated items or dashboard metrics, not nested page sections.
- Specify states: loading, empty, validation error, permission denied, destructive confirmation, and success feedback.
- Preserve accessibility expectations from shadcn/Radix components.
- If using a landing page, make the product or offer visible in the first viewport and keep the next section hinted.

## Output Contract

Return:

- design summary
- route/page map
- component inventory
- key interaction states
- responsive behavior
- theme notes
- implementation handoff checklist

## References

- Read `references/design-patterns.md` for template-specific design patterns.
- Use `assets/design-spec.md` as the prototype/design spec template.
