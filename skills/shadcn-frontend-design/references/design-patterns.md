# Shadcn Frontend Design Patterns

## Template Surfaces

| Need | Template surface |
|---|---|
| SaaS/product intro | landing |
| executive/ops metrics | dashboard or dashboard-2 |
| user/admin management | users |
| approval/task workflow | tasks |
| account/configuration | settings |
| login and onboarding | auth |
| exception states | errors |
| pricing or plan comparison | pricing |
| FAQ/help | faqs |

## Component Choices

| UX need | shadcn-compatible component |
|---|---|
| primary action | Button |
| filters | Input, Select, Popover, Calendar |
| binary setting | Switch or Checkbox |
| segmented state | Tabs |
| row actions | DropdownMenu |
| create/edit form | Dialog or Sheet |
| destructive confirmation | AlertDialog |
| detail panel | Sheet |
| toast feedback | Sonner or template toast |
| tabular operations | TanStack Table with shadcn table primitives |
| charts | Recharts cards from dashboard examples |

## Dashboard Design

- Put decision-critical metrics at the top.
- Use tables for repeated operational objects.
- Keep filters close to the table they affect.
- Put destructive or long-running actions behind confirmation.
- Show task status with badges and clear state labels.
- Keep dense pages quiet and utilitarian.

## Landing Design

- First viewport must show product/category and primary CTA.
- Use template sections instead of custom one-off layouts.
- Include proof only when it supports the conversion path.
- Avoid abstract decorative-only sections.

## Responsive Design

- Mobile: prioritize primary task, collapse sidebars, keep actions reachable.
- Tablet: preserve table scanning with fewer columns or detail sheets.
- Desktop: use full dashboard density and stable table widths.

## Theme

Use the template customizer and CSS variables. Prefer adapting an existing theme before defining a new palette.
