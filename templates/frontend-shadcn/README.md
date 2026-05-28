# Shadcn Dashboard Landing Frontend Template

Default frontend baseline:

```text
https://github.com/shadcnstore/shadcn-dashboard-landing-template
```

The upstream README currently documents two versions:

- `vite-version/`: React 19 + TypeScript + Vite
- `nextjs-version/`: Next.js 15 + TypeScript + App Router

Both use shadcn/ui v3, Radix UI, Tailwind CSS v4, Lucide React, TanStack Table, React Hook Form, Zod, Zustand, Recharts, and the template theme customizer.

## Recommended Setup

For internal Web admin systems, start with `vite-version/` unless the project specifically needs Next.js routing, SSR, or deployment conventions.

```bash
git clone https://github.com/shadcnstore/shadcn-dashboard-landing-template
cd shadcn-dashboard-landing-template/vite-version
pnpm install
pnpm dev
pnpm build
```

Use `nextjs-version/` when the project needs Next.js App Router:

```bash
cd shadcn-dashboard-landing-template/nextjs-version
pnpm install
pnpm dev
pnpm build
```

## Adaptation Rules

- Start from existing pages: dashboard, users, tasks, settings, auth, landing, errors.
- Keep shadcn/ui components and Tailwind CSS variables as the design system.
- Add typed API clients that match `templates/project-docs/api-spec.md`.
- Remove demo-only data from API-backed pages.
- Preserve dark/light mode and responsive layout behavior.

## Related Skills

- `webapp-frontend-shadcn`: implementation and API integration.
- `shadcn-frontend-design`: prototype and design handoff before coding.
