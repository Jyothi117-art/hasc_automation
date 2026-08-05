// utils/date-helper.ts
// Date helpers for boundary/expiry-dependent test data (e.g. TC_PAYMENT_006, TC_COUPON_003).

export function pastDateMMYY(yearsAgo = 1): string {
  const d = new Date();
  d.setFullYear(d.getFullYear() - yearsAgo);
  return `${String(d.getMonth() + 1).padStart(2, '0')}/${String(d.getFullYear()).slice(-2)}`;
}

export function futureDateMMYY(yearsAhead = 3): string {
  const d = new Date();
  d.setFullYear(d.getFullYear() + yearsAhead);
  return `${String(d.getMonth() + 1).padStart(2, '0')}/${String(d.getFullYear()).slice(-2)}`;
}

export function isoTimestamp(): string {
  return new Date().toISOString();
}
