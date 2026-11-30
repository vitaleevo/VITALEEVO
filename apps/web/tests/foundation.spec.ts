import { expect, test } from "@playwright/test";

test("identifica o ambiente em português de Angola", async ({ page }) => {
  const response = await page.goto("/");
  expect(response?.status()).toBe(200);
  expect(response?.headers()["x-content-type-options"]).toBe("nosniff");
  await expect(page.locator("html")).toHaveAttribute("lang", "pt-AO");
  await expect(page.getByRole("main").getByRole("heading", { level: 1 }))
    .toHaveText("Ambiente de desenvolvimento");
  await expect(page.getByText(/recolha de donativos.*desactivadas/)).toBeVisible();
  expect(await page.evaluate(() => document.documentElement.scrollWidth)).toBeLessThanOrEqual(
    page.viewportSize()!.width,
  );
});
