# RanchOps Pro — Global Suite Registry

Single source of truth for test case documentation and automation status, per
`03-standards/playwright-typescript-standards.md`'s Documentation Standards.

Status values: `📋 Planned`, `🔵 Active — In Progress`, `🟢 Active — Automated`, `⚠️ Failing`, `🚫 Deprecated`.

## Module KPI Index

Updated after Phase 2-4 generation (2026-11-03). Counts independently recounted from
the generated `.feature` files (`grep -c "Scenario:"`), not carried over from any
subagent's self-report. "Total TCs" = Functional + Generic (`FunctionalTestCases.md`)
+ UI (`UITestCases.md`) test cases for that module. "🟢 Automated" = scenarios actually
generated this run (Automation Candidate = YES only). "📋 Planned" = the remaining
NO/TBD test cases for that module, not yet eligible for automation.

| Module | Code | Total TCs | 📋 Planned | 🔵 In Progress | 🟢 Automated | ⚠️ Failing | 🚫 Deprecated |
|---|---|---|---|---|---|---|---|
| Authentication & Access | AUTH | 63 | 10 | 0 | 53 | 0 | 0 |
| Super Admin & Ranch Admin Management | SA | 39 | 1 | 0 | 38 | 0 | 0 |
| Ranch Configuration | RANCH | 55 | 1 | 0 | 54 | 0 | 0 |
| Booking Management | BOOK | 91 | 4 | 0 | 87 | 0 | 0 |
| Guest/Hunter Directory | GUEST | 34 | 1 | 0 | 33 | 0 | 0 |
| Staff & Guide Management | STAFF | 50 | 0 | 0 | 50 | 0 | 0 |
| Harvest Log & Compliance | HARVEST | 73 | 5 | 0 | 68 | 0 | 0 |
| Invoicing | INVOICE | 44 | 2 | 0 | 42 | 0 | 0 |
| Waivers & Document Workflow | WAIVER | 24 | 1 | 0 | 23 | 0 | 0 |
| Dashboard & Reporting | DASH | 28 | 0 | 0 | 28 | 0 | 0 |
| Guide Portal & Role-Based Visibility | GUIDE | 18 | 1 | 0 | 17 | 0 | 0 |
| Platform/Cross-Cutting Technical | PLATFORM | 21 | 0 | 0 | 21 | 0 | 0 |
| **Total** | | **540** | **26** | **0** | **514** | **0** | **0** |

> Source: `07-outputs/TestCases/FunctionalTestCases.md` (275 Functional + 58 Generic = 333)
> and `07-outputs/TestCases/UITestCases.md` (207 UI) = 540 test cases across 12 modules.
> The 26 "Planned" rows are test cases marked `Automation Candidate = NO` or `TBD` at
> generation time (e.g. camera-capture requiring a physical device, unconfirmed form
> fields, unresolved business rules per GapAnalysis.md) — they were intentionally not
> stubbed per `05-agents/playwright-typescript-agent.md`'s Constraints. GUIDE module's
> Guide Portal UI (dashboard, pricing-absence rendering, tag-count display) could not be
> live-verified this run (no Guide-role credentials available) — its 17 automated
> scenarios use documentation-derived locators marked `UNVERIFIED` in `guide-portal.page.ts`,
> routed through `withHeal()` so a future real run with genuine Guide credentials
> self-heals and logs drift. See `AutomationSummary.md` for the full generation report.

See `docs/add-scenario.md` for the workflow to add a new scenario and update this index.
