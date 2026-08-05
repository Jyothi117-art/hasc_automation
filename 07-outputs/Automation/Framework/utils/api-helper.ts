// utils/api-helper.ts
// Placeholder API helper for future API-level setup/teardown (e.g. seeding a
// non-serviceable pincode for TC_CHECKOUT_007, or an expired coupon for TC_COUPON_003).
// No API documentation is available for this PRD (see GapAnalysis.md) — implement
// against real endpoints once provided.

import { APIRequestContext, request } from '@playwright/test';

export async function createApiContext(baseURL: string): Promise<APIRequestContext> {
  return request.newContext({ baseURL });
}
