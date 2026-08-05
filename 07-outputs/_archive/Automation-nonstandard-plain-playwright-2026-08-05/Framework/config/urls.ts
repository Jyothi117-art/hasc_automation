// config/urls.ts
// Real, documented SauceDemo route paths relative to baseURL
// (RequirementAnalysis.md §12 — Application Understanding Document, Section 2).

export const ROUTES = {
  login: '/',
  inventory: '/inventory.html',
  productDetail: (id: string | number) => `/inventory-item.html?id=${id}`,
  cart: '/cart.html',
  checkoutStepOne: '/checkout-step-one.html',
  checkoutStepTwo: '/checkout-step-two.html',
  checkoutComplete: '/checkout-complete.html',
} as const;
