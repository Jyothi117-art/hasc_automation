import * as fs from 'fs';
import * as path from 'path';

const PASSWORDS_FILE = path.resolve(process.cwd(), 'resources', 'data', '.env.passwords');

let cache: Record<string, string> | null = null;

function loadPasswordFile(): Record<string, string> {
  if (cache) return cache;

  if (!fs.existsSync(PASSWORDS_FILE)) {
    throw new Error(
      `Missing resources/data/.env.passwords. Create it from the placeholder template before running authenticated scenarios.`,
    );
  }

  const content = fs.readFileSync(PASSWORDS_FILE, 'utf-8');
  const map: Record<string, string> = {};

  content.split(/\r?\n/).forEach((line) => {
    const trimmed = line.trim();
    if (!trimmed || trimmed.startsWith('#')) return;
    const separatorIndex = trimmed.indexOf('=');
    if (separatorIndex === -1) return;
    const key = trimmed.slice(0, separatorIndex).trim();
    const value = trimmed.slice(separatorIndex + 1).trim();
    map[key] = value;
  });

  cache = map;
  return map;
}

/**
 * Resolves a password value from resources/data/.env.passwords by key
 * (e.g., "ADMIN_PASSWORD", "RANCH_ADMIN_PASSWORD", "GUIDE_PASSWORD").
 * Never place real passwords inline in CSV data or feature files — reference the key only.
 */
export function resolvePassword(key: string): string {
  const map = loadPasswordFile();
  const value = map[key];
  if (!value) {
    throw new Error(`Password key "${key}" not found in resources/data/.env.passwords`);
  }
  return value;
}

/** Test-only helper to force a reload after mutating the password file. */
export function resetPasswordCache(): void {
  cache = null;
}
