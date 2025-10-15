FROM mcr.microsoft.com/playwright:v1.47.0-jammy
WORKDIR /app
COPY ../01-playwright-web /app
RUN npm ci && npx playwright install --with-deps
CMD ["npm","test"]
