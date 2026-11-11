/**
 * Centralized API endpoint path constants for RanchOps Pro.
 * Used by page objects (for page.waitForResponse matching) and by ApiFactory.
 *
 * Paths are relative to ConfigurationManager.config().apiBaseUrl.
 * Populate/extend per module as API Test Cases and Swagger/OpenAPI specs are confirmed.
 */
export const ApiEndpoints = {
  // Authentication & Access (AUTH)
  LOGIN: '/api/auth/login',
  LOGOUT: '/api/auth/logout',
  FORGOT_PASSWORD: '/api/auth/forgot-password',
  RESET_PASSWORD: '/api/auth/reset-password',

  // Super Admin & Ranch Admin Management (SA)
  RANCH_ADMINS: '/api/ranch-admins',

  // Ranch Configuration (RANCH)
  RANCHES: '/api/ranches',

  // Booking Management (BOOK)
  BOOKINGS: '/api/bookings',
  BOOKING_REQUESTS: '/api/bookings/requests',

  // Guest/Hunter Directory (GUEST)
  GUESTS: '/api/guests',

  // Staff & Guide Management (STAFF)
  GUIDES: '/api/guides',

  // Harvest Log & Compliance (HARVEST)
  HARVEST_LOGS: '/api/harvest-logs',
  ANIMAL_CATEGORIES: '/api/animal-categories',

  // Invoicing (INVOICE)
  INVOICES: '/api/invoices',

  // Waivers & Document Workflow (WAIVER)
  WAIVERS: '/api/waivers',

  // Dashboard & Reporting (DASH)
  DASHBOARD_SUMMARY: '/api/dashboard/summary',
} as const;

export type ApiEndpointKey = keyof typeof ApiEndpoints;
