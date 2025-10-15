# WesternUnion-Style QE Portfolio

A compact portfolio showcasing **mobile + web QA leadership** and **hands-on automation** aligned to the role *Associate Manager, Quality Engineering (Mobile Testing)*.

## Contents
- 01-playwright-web/ – Playwright (TypeScript) mobile-web + API examples, tracing, report
- 02-appium-mobile/ – Appium (Java + TestNG) Android sample (login + transfer flow stub)
- 03-api-contract/ – API tests (Playwright request) + pact-style schema example
- 04-sql/ – SQL scripts for data validation
- 05-ci/ – GitHub Actions workflow for matrixed automation
- 06-docs/ – Test Strategy, UAT checklist, Zephyr mapping, Metrics guide
- 07-docker/ – Containerized Playwright runner
- 08-metrics/ – CSV templates for QA KPIs

## Quick Start
```bash
cd 01-playwright-web && npm ci && npx playwright install --with-deps && npm test
cd ../02-appium-mobile && ./mvnw -q -DskipTests=false test
cd ../03-api-contract && npm ci && npm test
```

## Push to GitHub
```bash
git init
git add .
git commit -m "QE portfolio: web+mobile automation, CI, docs, metrics"
git branch -M main
git remote add origin https://github.com/K88Biggs/wu-qe-portfolio.git
git push -u origin main
```
