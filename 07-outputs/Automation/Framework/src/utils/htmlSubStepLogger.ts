import { logger } from './logger';

export type SubStepBadge = 'success' | 'info' | 'warning' | 'failure' | 'softFailure';

export interface SubStepEntry {
  scenarioName: string;
  badge: SubStepBadge;
  message: string;
  timestamp: string;
}

/**
 * HTML sub-step badge logger for the Cucumber report.
 * Each call records a timestamped, badge-tagged entry attached to the current
 * scenario's step output, consumed by src/report/custom scripts when assembling
 * the enhanced multiple-cucumber-html-reporter output.
 */
export class HTMLSubStepLogger {
  private readonly entries: SubStepEntry[] = [];

  constructor(private readonly scenarioName: string) {}

  private record(badge: SubStepBadge, message: string): void {
    const entry: SubStepEntry = {
      scenarioName: this.scenarioName,
      badge,
      message,
      timestamp: new Date().toISOString(),
    };
    this.entries.push(entry);
    logger.info(`[${badge.toUpperCase()}] ${this.scenarioName} :: ${message}`);
  }

  public async success(message: string): Promise<void> {
    this.record('success', message);
  }

  public async info(message: string): Promise<void> {
    this.record('info', message);
  }

  public async warning(message: string): Promise<void> {
    this.record('warning', message);
  }

  public async logFailure(message: string): Promise<void> {
    this.record('failure', message);
  }

  public async softFailure(message: string): Promise<void> {
    this.record('softFailure', message);
  }

  public getEntries(): SubStepEntry[] {
    return [...this.entries];
  }
}
