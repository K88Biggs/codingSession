import { test, expect } from '@playwright/test';
test('loads', async ({ page }) => {
  await page.goto('https://example.org');
  await expect(page.locator('h1')).toContainText('Example Domain');
});
