// config/environments.ts
// SauceDemo has a single live public environment — no DEV/QA/UAT split exists
// (see TestPlan.md Section 8).

export const CURRENT_BASE_URL = process.env.BASE_URL || 'https://www.saucedemo.com';
