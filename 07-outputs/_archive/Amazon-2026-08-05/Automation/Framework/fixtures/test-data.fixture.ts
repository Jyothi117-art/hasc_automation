// fixtures/test-data.fixture.ts
// Loads externalized JSON test data. See test-data/users.json and test-data/products.json.
// Per 03-standards/automation-standards.md — hardcoded values must be avoided.

import usersData from '../test-data/users.json';
import productsData from '../test-data/products.json';

export interface TestUser {
  key: string;
  email: string;
  password: string;
  mobile: string;
}

export interface TestProduct {
  key: string;
  name: string;
  category: string;
  inStock: boolean;
}

export const users = usersData as TestUser[];
export const products = productsData as TestProduct[];

export function getUser(key: string): TestUser {
  const user = users.find((u) => u.key === key);
  if (!user) throw new Error(`Test user not found for key: ${key}`);
  return user;
}

export function getProduct(key: string): TestProduct {
  const product = products.find((p) => p.key === key);
  if (!product) throw new Error(`Test product not found for key: ${key}`);
  return product;
}
