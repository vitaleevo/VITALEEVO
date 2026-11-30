import { defineConfig, devices } from "@playwright/test";

export default defineConfig({
  testDir: "./tests",
  reporter: [["list"], ["html", { open: "never" }]],
  use: {
    baseURL: "http://127.0.0.1:3000",
    trace: "retain-on-failure",
  },
  projects: [
    {
      name: "mobile",
      testMatch: "**/foundation.spec.ts",
      use: { ...devices["Desktop Chrome"], viewport: { width: 320, height: 720 } },
    },
    { name: "desktop", testMatch: "**/foundation.spec.ts", use: { ...devices["Desktop Chrome"] } },
    ...(process.env.ATENDE_E2E_KEYCLOAK === "1" ? [{
      name: "keycloak",
      testMatch: "**/keycloak.spec.ts",
      use: { ...devices["Desktop Chrome"], trace: "off" as const, screenshot: "off" as const },
    }] : []),
  ],
  webServer: {
    command: "npm run start",
    url: "http://127.0.0.1:3000",
    reuseExistingServer: false,
  },
});
