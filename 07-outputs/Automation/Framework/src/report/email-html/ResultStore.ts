import { Status } from '@cucumber/cucumber';

export interface ScenarioResult {
  name: string;
  tags: string[];
  status: Status;
  startedAt: string;
  endedAt?: string;
}

/**
 * In-memory store of scenario results for the current run, consumed by
 * HtmlEmailReport in the AfterAll hook to build the post-run email summary.
 */
class ResultStoreSingleton {
  private results: ScenarioResult[] = [];

  public recordScenarioStart(name: string, tags: string[]): void {
    this.results.push({
      name,
      tags,
      status: Status.UNKNOWN,
      startedAt: new Date().toISOString(),
    });
  }

  public recordScenarioEnd(name: string, status: Status): void {
    const result = [...this.results].reverse().find((r) => r.name === name && !r.endedAt);
    if (result) {
      result.status = status;
      result.endedAt = new Date().toISOString();
    }
  }

  public getAll(): ScenarioResult[] {
    return [...this.results];
  }

  public getSummary(): { total: number; passed: number; failed: number; skipped: number } {
    const total = this.results.length;
    const passed = this.results.filter((r) => r.status === Status.PASSED).length;
    const failed = this.results.filter((r) => r.status === Status.FAILED).length;
    const skipped = this.results.filter((r) => r.status === Status.SKIPPED).length;
    return { total, passed, failed, skipped };
  }

  public reset(): void {
    this.results = [];
  }
}

export const ResultStore = new ResultStoreSingleton();
