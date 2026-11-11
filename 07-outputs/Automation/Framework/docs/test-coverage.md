# RanchOps Pro — Global Scenario Registry

Tracks every automated Gherkin scenario across the framework, mapped back to its source
Test Case ID in `07-outputs/TestCases/FunctionalTestCases.md`. Updated whenever a new
feature file/scenario is added (see `docs/add-scenario.md`).

Empty at scaffold time (Phase 1) — populated during Phase 2 (feature files + Page Objects)
and Phase 3 (step definitions).

| Scenario | Feature File | Suite | Tags | Test Case ID | Module | Status |
|---|---|---|---|---|---|---|
| 5 scenarios (see feature file) | features/smoke/book.feature | smoke | @smoke | TC_BOOK_001, TC_BOOK_014, TC_UI_BOOK_001/002/007 | BOOK | 🟢 Active — Automated |
| 83 scenarios (see feature file) | features/regression/book.feature | regression | @regression | TC_BOOK_002-045 (excl. 021, TBD), TC_GEN_BOOK_001-012, TC_UI_BOOK_003-034 (excl. 007/019/022) | BOOK | 🟢 Active — Automated |
| 1 scenario (see feature file) | features/smoke/guest.feature | smoke | @smoke | TC_UI_GUEST_001 | GUEST | 🟢 Active — Automated |
| 32 scenarios (see feature file) | features/regression/guest.feature | regression | @regression, @sanity (1) | TC_GUEST_001-020, TC_UI_GUEST_002-014 (excl. 008, TBD) | GUEST | 🟢 Active — Automated |
| 21 scenarios (see feature file) | features/regression/platform.feature | regression | @regression | TC_PLATFORM_001-012, TC_GEN_PLATFORM_001-002, TC_UI_PLATFORM_001-007 | PLATFORM | 🟢 Active — Automated |

Skipped (Automation Candidate = TBD in FunctionalTestCases.md/UITestCases.md, per 05-agents/playwright-typescript-agent.md's TBD skip rule): TC_BOOK_021, TC_UI_BOOK_019, TC_UI_BOOK_022, TC_UI_GUEST_008.

## Legend

- **Suite**: `smoke` \| `regression` \| `e2e` \| `sanity`
- **Status**: `📋 Planned` \| `🔵 Active — In Progress` \| `🟢 Active — Automated` \| `⚠️ Failing` \| `🚫 Deprecated`
