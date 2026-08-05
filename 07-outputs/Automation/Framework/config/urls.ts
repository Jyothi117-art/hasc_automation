// config/urls.ts
// Route paths relative to baseURL. Placeholder paths pending confirmation
// against the real application (no Figma/UI design is available for this PRD).

export const ROUTES = {
  home: '/',
  register: '/register',
  login: '/login',
  search: '/search',
  productDetails: (productId: string) => `/products/${productId}`,
  cart: '/cart',
  checkout: '/checkout',
  payment: '/checkout/payment',
  orderConfirmation: '/order-confirmation',
  orderHistory: '/orders',
} as const;
