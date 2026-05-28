# Shadcn Dashboard Template Patterns

## Source Template

Repository: `https://github.com/shadcnstore/shadcn-dashboard-landing-template`

The README describes two versions:

- `vite-version/`: React + TypeScript + Vite
- `nextjs-version/`: Next.js 15 + TypeScript + App Router

Both share a similar design system and component structure.

## Common Structure

Vite version:

```text
src/app/                 demo pages and applications
src/app/dashboard/       dashboard variant
src/app/landing/         landing page
src/app/auth/            auth pages
src/app/tasks/           task/data table demo
src/app/users/           user management demo
src/app/settings/        settings forms
src/components/ui/       shadcn/ui components
src/components/layouts/  layout components
src/hooks/               custom hooks
src/lib/                 utilities and config
src/types/               TypeScript types
```

Next.js version:

```text
src/app/(auth)/          auth route group
src/app/(dashboard)/     dashboard route group
src/app/landing/         landing page
src/components/          shared components
src/hooks/
src/lib/
src/types/
```

## Feature Mapping

| Feature need | Start from |
|---|---|
| admin CRUD list | users or tasks app |
| approval queue | tasks table plus status filters |
| system config form | settings pages |
| metrics dashboard | dashboard or dashboard-2 |
| login/auth | auth pages |
| product prototype | landing page sections |
| error states | errors pages |

## API Integration

Create a small typed client layer for backend calls. Keep DTO names close to `api-spec.md`.

Recommended shape:

```text
src/lib/api-client.ts
src/types/api.ts
src/features/<module>/api.ts
src/features/<module>/components/
```

If the template already has a local feature structure, follow it instead of forcing this exact layout.

## Tables

Use TanStack Table when a page needs:

- column visibility
- sorting
- filtering
- pagination
- row actions
- selection

Keep column definitions typed and near the feature page or feature module.

## Forms

Use React Hook Form + Zod when a form needs validation or complex defaults.

Prefer shadcn form components and keep validation messages inline.

## Styling

- Use Tailwind CSS v4 utilities and existing CSS variables.
- Preserve dark/light behavior.
- Use template spacing and layout rhythm.
- Use existing cards for repeated entities, not nested card stacks.
- Keep dense operational screens practical: scan-friendly tables, filters, and side panels.

## Build Gate

Run from the chosen version directory:

```bash
pnpm lint
pnpm build
```

If lint is not configured or fails due to pre-existing template issues, record it and still run `pnpm build`.
