import * as fs from 'fs';
import { parse } from 'csv-parse/sync';

/**
 * Single loader for RanchOps Pro's pipe-delimited CSV test data format.
 * Do not introduce a second CSV parsing utility — extend this one.
 */

export interface DataRow {
  Key: string;
  [column: string]: string;
}

const fileCache = new Map<string, DataRow[]>();

function loadCsv(filePath: string): DataRow[] {
  if (fileCache.has(filePath)) {
    return fileCache.get(filePath) as DataRow[];
  }

  if (!fs.existsSync(filePath)) {
    throw new Error(`Data file not found: ${filePath}`);
  }

  const content = fs.readFileSync(filePath, 'utf-8');
  const rows = parse(content, {
    delimiter: '|',
    columns: true,
    skip_empty_lines: true,
    trim: true,
  }) as DataRow[];

  fileCache.set(filePath, rows);
  return rows;
}

/**
 * Extracts the @DataFile:<path> tag value from a scenario's tag list.
 */
export function resolveDataFileTag(tags: string[]): string | undefined {
  const tag = tags.find((t) => t.startsWith('@DataFile:'));
  return tag ? tag.replace('@DataFile:', '') : undefined;
}

/**
 * Extracts the @Key:<id> tag value from a scenario's tag list.
 */
export function resolveKeyTag(tags: string[]): string | undefined {
  const tag = tags.find((t) => t.startsWith('@Key:'));
  return tag ? tag.replace('@Key:', '') : undefined;
}

/**
 * Loads the row matching the given Key from the given pipe-delimited CSV file.
 */
export async function loadRowByKey(filePath: string, key: string): Promise<Record<string, unknown>> {
  const rows = loadCsv(filePath);
  const row = rows.find((r) => r.Key === key);
  if (!row) {
    throw new Error(`Key "${key}" not found in data file "${filePath}"`);
  }
  return row;
}

/** Test-only helper to force a reload after mutating a CSV file on disk. */
export function clearCsvCache(): void {
  fileCache.clear();
}
