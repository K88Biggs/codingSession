import { test, expect } from '@playwright/test';
test.describe('Mobile Web Smoke', () => {
  test('home has title', async ({ page }) => {
    await page.goto('https://example.org');
    await expect(page).toHaveTitle(/Example/);
  });
});