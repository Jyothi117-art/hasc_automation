/**
 * Environment helpers for RanchOps Pro automation.
 * Resolves the active environment name and the path to its .env file.
 */

export type EnvName = 'DEV' | 'STG' | 'SBX' | 'PRD';

const SUPPORTED_ENVS: EnvName[] = ['DEV', 'STG', 'SBX', 'PRD'];

/**
 * Returns the active environment, read from process.env.ENV.
 * Defaults to DEV — this project currently only has a confirmed Dev environment
 * (see TestPlan.md Section 6/9/15); STG/SBX/PRD placeholders are scaffolded for
 * future use but are not yet validated environments.
 */
export function getActiveEnv(): EnvName {
  const raw = (process.env.ENV ?? 'DEV').toUpperCase();
  if (!SUPPORTED_ENVS.includes(raw as EnvName)) {
    throw new Error(`Unsupported ENV "${raw}". Supported values: ${SUPPORTED_ENVS.join(', ')}`);
  }
  return raw as EnvName;
}

export function getEnvFilePath(env: EnvName = getActiveEnv()): string {
  return `resources/.env.${env}`;
}

export function isProdLikeEnv(env: EnvName = getActiveEnv()): boolean {
  return env === 'PRD';
}
