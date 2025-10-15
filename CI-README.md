# CI Setup (GitHub Actions)

Place `.github/workflows/qa-mono-ci.yml` in your repository. It runs:

- **.NET E2E** (Playwright, Selenium, API/SQL): uses `E2E.csproj`
- **TypeScript** (Playwright + Cypress): uses `/web-tests-ts`
- **Java** (Selenium + TestNG): uses `/java-tests`
- **Summary** job posts a consolidated status to the run summary.

## Secrets (optional)
- `E2E_SQL_CONN` – SQL connection string for DB validations.

## Artifacts
- `.NET` TRX + Playwright run metadata
- Cypress videos/screenshots
- Java Surefire reports

Adjust paths if your repo layout differs.
