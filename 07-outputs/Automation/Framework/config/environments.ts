// config/environments.ts
// Centralized environment configuration. Per TestPlan.md Section 8, exact
// environment URLs are not specified in the PRD — confirm with DevOps before use.

export type Environment = 'DEV' | 'QA' | 'SIT' | 'UAT' | 'STAGE' | 'PROD';

export const ENV: Environment = (process.env.TEST_ENV as Environment) || 'QA';

export const CURRENT_BASE_URL = process.env.BASE_URL || 'https://qa.example-amazon-clone.com';
