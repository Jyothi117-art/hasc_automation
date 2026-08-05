// utils/random-data.ts
// Dynamic test data generation — avoids hardcoded/duplicate values across parallel runs.

export function randomEmail(prefix = 'qa.user'): string {
  return `${prefix}.${Date.now()}.${Math.floor(Math.random() * 10000)}@test-mail.com`;
}

export function randomMobileNumber(): string {
  const suffix = Math.floor(1000000 + Math.random() * 8999999);
  return `9${suffix}`;
}

export function randomCouponLikeString(length = 8): string {
  const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789';
  return Array.from({ length }, () => chars[Math.floor(Math.random() * chars.length)]).join('');
}

export function randomFullName(): string {
  const first = ['Alex', 'Priya', 'Jordan', 'Sam', 'Riya', 'Chris'];
  const last = ['Sharma', 'Patel', 'Smith', 'Lee', 'Khan', 'Brown'];
  return `${first[Math.floor(Math.random() * first.length)]} ${last[Math.floor(Math.random() * last.length)]}`;
}
