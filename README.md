# Selenium Automation Framework

A production-style Selenium WebDriver framework built with Java, TestNG, and Maven. It demonstrates clean architecture, reusable page objects, robust waits, and CI-ready automation practices for a professional GitHub portfolio.

## What this project demonstrates

- Page Object Model (POM) for maintainable UI automation
- Driver factory pattern for browser lifecycle management
- Explicit waits and resilient element interactions
- Config-driven test execution for different environments
- Structured logging and failure screenshots
- TestNG-based regression and smoke coverage
- CI workflow ready for GitHub Actions

## Tech stack

- Java 17
- Selenium WebDriver 4
- TestNG
- Maven
- Log4j2
- WebDriverManager
- OWNER Config

## Project structure

`	ext
src/main/java/com/keithcontridas/
  config/        Configuration management
  driver/        Browser and WebDriver factory
  exception/     Custom exceptions
  listener/      TestNG listener
  pages/         Page Object Model classes
  utils/         Logging, waits, screenshots
src/test/java/com/keithcontridas/
  base/          Base test setup and teardown
  tests/         Selenium test cases
src/test/resources/
  testng.xml     Test suite definition
`

## Prerequisites

- JDK 17+
- Maven 3.8+
- Chrome/Firefox/Edge installed locally (or use WebDriverManager)

## Run locally

`ash
mvn test -Dbrowser=chrome -Denvironment=qa
`

To run headless:

`ash
mvn test -Dbrowser=chrome -Denvironment=qa -Dheadless=true
`

## Portfolio highlights

This framework is structured to look and behave like an enterprise-grade automation suite:

- Clear separation of concerns
- Reusable page objects
- Centralized configuration
- Professional logging and reporting hooks
- CI/CD-ready execution flow

## CI

GitHub Actions is configured in .github/workflows/ci.yml to build and run the suite automatically on push and pull request.

## Next steps

- Add richer reporting with Allure or Extent Reports
- Expand coverage with API and database checks
- Integrate with Docker for repeatable execution
- Add parallel execution and flaky test retry strategies
