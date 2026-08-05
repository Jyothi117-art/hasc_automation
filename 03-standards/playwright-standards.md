# Playwright Automation Standards

## Objective

Establish enterprise-grade Playwright automation standards to ensure all AI-generated scripts and frameworks are maintainable, scalable, reusable, and CI/CD-ready.

These standards apply to all Playwright automation produced by this QA-AI-Framework.

---

## Technology Stack

| Layer | Choice |
|---|---|
| Automation Tool | Playwright |
| Language | TypeScript |
| Test Runner | Playwright Test (`@playwright/test`) |
| Design Pattern | Page Object Model (POM) |
| Assertions | Playwright built-in `expect` |
| Reporting | Playwright HTML Reporter + Allure |
| Parallel Execution | Playwright workers |
| CI/CD | GitHub Actions / Jenkins / Azure DevOps |

---

## Project Structure

```
playwright-automation/
├── playwright.config.ts          # Global config
├── package.json
├── tsconfig.json
├── .env                          # Environment variables (never commit secrets)
├── .env.example                  # Safe template committed to source control
├── fixtures/
│   ├── base.fixture.ts           # Extended test fixture with page objects
│   └── test-data.fixture.ts      # Test data fixtures
├── pages/                        # Page Object classes
│   ├── BasePage.ts
│   ├── LoginPage.ts
│   ├── RegistrationPage.ts
│   └── ...
├── tests/                        # Test spec files
│   ├── registration/
│   │   └── registration.spec.ts
│   ├── login/
│   │   └── login.spec.ts
│   └── e2e/
│       └── checkout.e2e.spec.ts
├── test-data/
│   ├── users.json
│   └── products.json
├── utils/
│   ├── api-helper.ts
│   ├── date-helper.ts
│   └── random-data.ts
├── config/
│   ├── environments.ts
│   └── urls.ts
└── reports/
    └── .gitkeep
```

---

## playwright.config.ts Standards

Every project must define a `playwright.config.ts` at root level with:

- `testDir`: point to `./tests`
- `timeout`: 30000ms per test (override per-test only when justified)
- `retries`: 2 on CI, 0 locally
- `workers`: 4 on CI, 1 locally for debugging
- `reporter`: `[['html'], ['allure-playwright']]`
- `use.baseURL`: loaded from environment variable `BASE_URL`
- `use.trace`: `'on-first-retry'`
- `use.screenshot`: `'only-on-failure'`
- `use.video`: `'retain-on-failure'`
- `use.headless`: `true` on CI, configurable locally

```typescript
// playwright.config.ts
import { defineConfig, devices } from '@playwright/test';

export default defineConfig({
  testDir: './tests',
  timeout: 30_000,
  retries: process.env.CI ? 2 : 0,
  workers: process.env.CI ? 4 : undefined,
  reporter: [['html', { outputFolder: 'reports/html' }]],
  use: {
    baseURL: process.env.BASE_URL ?? 'http://localhost:3000',
    trace: 'on-first-retry',
    screenshot: 'only-on-failure',
    video: 'retain-on-failure',
    headless: true,
  },
  projects: [
    { name: 'chromium', use: { ...devices['Desktop Chrome'] } },
    { name: 'firefox', use: { ...devices['Desktop Firefox'] } },
    { name: 'webkit', use: { ...devices['Desktop Safari'] } },
  ],
});
```

---

## Page Object Model (POM) Standards

### File Naming

- One Page Object per application page or major component.
- File name: `<PageName>Page.ts` — e.g., `LoginPage.ts`, `CheckoutPage.ts`.
- Class name must match file name: `export class LoginPage`.

### Class Structure (Required Sections in Order)

1. `// --- Locators ---`
2. `// --- Navigation ---`
3. `// --- Actions ---`
4. `// --- Assertions ---`

### BasePage

All Page Objects must extend `BasePage`:

```typescript
// pages/BasePage.ts
import { Page, Locator } from '@playwright/test';

export abstract class BasePage {
  constructor(protected readonly page: Page) {}

  async waitForPageLoad(): Promise<void> {
    await this.page.waitForLoadState('domcontentloaded');
  }

  async takeScreenshot(name: string): Promise<void> {
    await this.page.screenshot({ path: `reports/screenshots/${name}.png` });
  }
}
```

### Page Object Example

```typescript
// pages/LoginPage.ts
import { Page, Locator } from '@playwright/test';
import { BasePage } from './BasePage';

export class LoginPage extends BasePage {
  // --- Locators ---
  private readonly emailInput: Locator;
  private readonly passwordInput: Locator;
  private readonly loginButton: Locator;
  private readonly errorMessage: Locator;

  constructor(page: Page) {
    super(page);
    this.emailInput    = page.getByTestId('email-input');
    this.passwordInput = page.getByTestId('password-input');
    this.loginButton   = page.getByRole('button', { name: 'Login' });
    this.errorMessage  = page.getByTestId('login-error');
  }

  // --- Navigation ---
  async navigate(): Promise<void> {
    await this.page.goto('/login');
    await this.waitForPageLoad();
  }

  // --- Actions ---
  async login(email: string, password: string): Promise<void> {
    await this.emailInput.fill(email);
    await this.passwordInput.fill(password);
    await this.loginButton.click();
  }

  // --- Assertions ---
  async assertErrorMessage(message: string): Promise<void> {
    await expect(this.errorMessage).toBeVisible();
    await expect(this.errorMessage).toHaveText(message);
  }
}
```

---

## Locator Standards

Prefer locators in this exact priority order:

| Priority | Strategy | Example |
|---|---|---|
| 1 | `getByTestId('...')` | `page.getByTestId('submit-btn')` |
| 2 | `getByRole('...', { name: '...' })` | `page.getByRole('button', { name: 'Login' })` |
| 3 | `getByLabel('...')` | `page.getByLabel('Email Address')` |
| 4 | `getByPlaceholder('...')` | `page.getByPlaceholder('Enter email')` |
| 5 | `getByText('...')` | `page.getByText('Confirm Order')` |
| 6 | CSS with `id` or stable class | `page.locator('#submit-btn')` |
| 7 | CSS selector | `page.locator('.login-form button')` |
| 8 | XPath | Use only as last resort |

**Never use:**
- Index-based locators: `nth(0)` without a stable parent
- Layout-based locators: `locator('div > div > button')`
- Auto-generated or dynamic class names

---

## Test Spec File Standards

### File Naming

- Format: `<module>.<type>.spec.ts`
- Examples: `login.spec.ts`, `checkout.e2e.spec.ts`, `search.regression.spec.ts`

### Test Structure

```typescript
import { test, expect } from '../fixtures/base.fixture';

test.describe('Login Module', () => {
  test.beforeEach(async ({ loginPage }) => {
    await loginPage.navigate();
  });

  test('TC_LOGIN_001 - Successful login with valid credentials', async ({ loginPage, dashboardPage }) => {
    await loginPage.login(process.env.VALID_EMAIL!, process.env.VALID_PASSWORD!);
    await expect(dashboardPage.welcomeMessage).toBeVisible();
  });

  test('TC_LOGIN_002 - Login rejected with invalid password', async ({ loginPage }) => {
    await loginPage.login('user@example.com', 'WrongPass!');
    await loginPage.assertErrorMessage('Invalid email or password');
  });
});
```

### Test ID in Name

- Every test name must start with the Test Case ID from the functional test suite.
- Format: `TC_<MODULE>_<NNN> - <readable description>`

### Test Independence

- Every test must be fully independent — no shared state across tests.
- Use `test.beforeEach` for navigation/setup.
- Never rely on test execution order.
- Clean up test data in `test.afterEach` or `test.afterAll` where applicable.

---

## Fixture Standards

Fixtures replace direct `new Page()` calls in tests and inject Page Objects:

```typescript
// fixtures/base.fixture.ts
import { test as base } from '@playwright/test';
import { LoginPage } from '../pages/LoginPage';
import { DashboardPage } from '../pages/DashboardPage';

type Pages = {
  loginPage: LoginPage;
  dashboardPage: DashboardPage;
};

export const test = base.extend<Pages>({
  loginPage:     async ({ page }, use) => { await use(new LoginPage(page)); },
  dashboardPage: async ({ page }, use) => { await use(new DashboardPage(page)); },
});

export { expect } from '@playwright/test';
```

---

## Synchronization Standards

Always use:

- Playwright's built-in auto-waiting — `click()`, `fill()`, `type()` auto-wait for actionability.
- `waitForLoadState('networkidle')` after navigation only when SPAs require it.
- `waitForSelector` / `waitForResponse` for dynamic content.
- `expect(locator).toBeVisible()` or `toBeEnabled()` before interaction in edge cases.

Never use:

```typescript
// BAD
await page.waitForTimeout(3000); // Fixed sleep — forbidden
```

---

## Assertion Standards

- Use `expect` from `@playwright/test` exclusively.
- Every test must have at least one assertion.
- Assert business outcomes, not internal implementation details.
- Prefer soft assertions (`expect.soft`) only for non-critical multi-check flows.

Common assertions:

```typescript
await expect(locator).toBeVisible();
await expect(locator).toHaveText('Expected Text');
await expect(locator).toHaveValue('form value');
await expect(locator).toBeEnabled();
await expect(locator).toBeDisabled();
await expect(page).toHaveURL(/dashboard/);
await expect(page).toHaveTitle('Home Page');
```

---

## Test Data Standards

- All credentials, URLs, and environment values must be in `.env` files.
- Static test data (users, products) must be in `test-data/*.json`.
- Use `@faker-js/faker` for dynamic/random data generation.
- Never hardcode passwords, emails, or sensitive values directly in test files.
- Use environment-specific data: `config/environments.ts` maps ENV → URLs + data sets.

```typescript
// config/environments.ts
export const environments = {
  qa:  { baseUrl: 'https://qa.myapp.com',  apiUrl: 'https://api.qa.myapp.com' },
  uat: { baseUrl: 'https://uat.myapp.com', apiUrl: 'https://api.uat.myapp.com' },
};
```

---

## Tagging / Grouping Standards

Tag tests for selective execution:

```typescript
test('TC_LOGIN_001 - @smoke @regression Successful login', ...)
test('TC_PAYMENT_001 - @regression @p1 Valid card payment', ...)
```

Required tags: `@smoke`, `@regression`, `@p1`, `@p2`, `@p3`, `@p4`

Run by tag:

```bash
npx playwright test --grep @smoke
npx playwright test --grep @regression
```

---

## Parallel Execution Standards

- Tests within the same `test.describe` block run sequentially by default.
- Use `test.describe.configure({ mode: 'parallel' })` for independent describe blocks.
- Never share browser context across parallel tests.
- Database-seeding tests must run serially: `test.describe.configure({ mode: 'serial' })`.

---

## Reporting Standards

Every execution must produce:

- **HTML Report**: `reports/html/index.html` (Playwright built-in)
- **Allure Report**: `reports/allure/` (allure-playwright)
- **Screenshots**: captured automatically on failure
- **Video**: retained on failure
- **Trace**: captured on first retry (`trace: 'on-first-retry'`)

---

## CI/CD Standards

### GitHub Actions Example

```yaml
name: Playwright Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-node@v4
        with: { node-version: '20' }
      - run: npm ci
      - run: npx playwright install --with-deps
      - run: npx playwright test
        env:
          CI: true
          BASE_URL: ${{ secrets.BASE_URL }}
          VALID_EMAIL: ${{ secrets.VALID_EMAIL }}
          VALID_PASSWORD: ${{ secrets.VALID_PASSWORD }}
      - uses: actions/upload-artifact@v4
        if: always()
        with:
          name: playwright-report
          path: reports/
```

---

## Security Standards

- Never commit `.env` files — add to `.gitignore`.
- Always provide `.env.example` with placeholder values.
- Use CI/CD secrets for all credentials.
- Never log passwords, tokens, or PII in test output.

---

## Code Quality Standards

- All files must use TypeScript strict mode.
- Use `async/await` — never `.then()` chaining in test code.
- All Page Object methods must be `async`.
- Avoid `any` type — use proper interfaces.
- Follow ESLint + Prettier configuration from the project root.
- Extract shared helpers to `utils/` — never duplicate logic across Page Objects.

---

## AI Generation Compliance

AI-generated Playwright scripts must:

- Follow all standards in this document.
- Map every generated test to a Test Case ID from `07-outputs/TestCases/FunctionalTestCases.md`.
- Use the Page Object from `pages/` rather than inline locators in spec files.
- Externalize all test data.
- Include `@smoke`, `@regression`, and priority tags on every test.
- Output Page Object files to `07-outputs/Automation/PageObjects/`.
- Output test spec files to `07-outputs/Automation/Scripts/`.
- Output framework scaffold to `07-outputs/Automation/Framework/`.

---

## Deliverables Checklist

Before finalizing, verify:

- [ ] `playwright.config.ts` follows config standards
- [ ] All Page Objects extend `BasePage`
- [ ] Locators follow priority order
- [ ] No hardcoded waits (`waitForTimeout`)
- [ ] No hardcoded credentials
- [ ] Every test has a TC ID in its name
- [ ] Every test has at least one assertion
- [ ] Tests are independent
- [ ] Tags applied (`@smoke`, `@regression`, priority)
- [ ] CI/CD workflow file exists
- [ ] Reports configured
- [ ] `.env.example` committed, `.env` gitignored
