---
name: webapp-frontend-shadcn
description: Implement or review React TypeScript frontend modules based on the GitHub shadcn-dashboard-landing-template, including Vite or Next.js routes, shadcn/ui components, Tailwind CSS v4 styling, TanStack Table data pages, React Hook Form/Zod forms, Zustand state, auth flows, dashboard navigation, landing pages, and backend API contract alignment. Use for frontend development after choosing the shadcn dashboard landing template.
---

# Webapp Frontend Shadcn

## Template Baseline

Use the GitHub template `shadcnstore/shadcn-dashboard-landing-template` as the frontend baseline. It provides:

- `vite-version/` for React + TypeScript + Vite development.
- `nextjs-version/` for Next.js 15 App Router projects.
- shadcn/ui v3, Radix UI, Tailwind CSS v4, Lucide React, TanStack Table, React Hook Form, Zod, Zustand, Recharts, and theme customization.

Choose one version per project and keep feature work inside that chosen version.

## Workflow

1. Read `docs/api-spec.md`, the chosen template version structure, and the target page/workflow.
2. Map the feature to an existing template area before creating new structure:
   - dashboard overview for metrics
   - users/tasks for CRUD and data table flows
   - settings for profile/config forms
   - auth for login/signup/password flows
   - landing for marketing/prototype pages
3. Add API clients and typed DTOs before wiring pages.
4. Build page state, data table columns, filters, dialogs/sheets, forms, loading, empty, and error states.
5. Preserve theme, layout, sidebar, auth route, and responsive behavior from the template.
6. Run `pnpm lint` if available, then `pnpm build`.

## Rules

- Prefer existing shadcn/ui and template components over custom components.
- Use Lucide React icons from the template icon stack.
- Use TanStack Table for non-trivial admin tables.
- Use React Hook Form + Zod for create/edit/search forms that need validation.
- Keep backend field names aligned with `api-spec.md`.
- Do not leave permanent mock data in final API-backed pages.
- Do not rewrite the global theme/customizer unless the task is specifically design-system work.

## References

- Read `references/shadcn-template-patterns.md` for structure and implementation patterns.
- Use `assets/shadcn-page-checklist.md` before handoff.
