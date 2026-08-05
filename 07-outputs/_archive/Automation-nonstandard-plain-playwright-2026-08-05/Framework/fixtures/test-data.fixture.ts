// fixtures/test-data.fixture.ts
// Loads externalized JSON test data — see test-data/users.json and test-data/checkout.json.
// Per 03-standards/automation-standards.md — hardcoded values must be avoided.

import usersData from '../test-data/users.json';
import checkoutData from '../test-data/checkout.json';

export interface SauceUser {
  key: string;
  username: string;
  password: string;
  behaviour: string;
}

export const users = usersData as SauceUser[];
export const checkout = checkoutData as Record<string, { firstName: string; lastName: string; postalCode: string }>;

export function getUser(key: string): SauceUser {
  const user = users.find((u) => u.key === key);
  if (!user) throw new Error(`Test user not found for key: ${key}`);
  return user;
}
