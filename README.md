# Playwright Java Test Project

This is a Maven + JUnit 5 Playwright project.

## Requirements

- Java 21
- Maven

## Install Browser Binaries

```powershell
mvn exec:java "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=install"
```

## Run Tests

```powershell
mvn test
```

Test execution creates Allure result files in `target/allure-results`.

## Allure Reports

Generate the Allure report:

```powershell
mvn allure:report
```

The generated report is written to `target/site/allure-maven-plugin`.

Open an interactive Allure report:

```powershell
mvn allure:serve
```

## CI

GitHub Actions runs the Playwright test suite on every push to `main`.

The workflow generates an Allure HTML report and uploads it as the `allure-html-report` artifact.

## Useful Test Options

Tests run in headed mode by default, so the browser window opens visibly.

Run in headless mode:

```powershell
mvn test -Dheadless=true
```

Run against a different browser:

```powershell
mvn test -Dbrowser=firefox
mvn test -Dbrowser=webkit
```

Run against a different base URL:

```powershell
mvn test -DbaseUrl=https://playwright.dev
```

## Project Structure

```text
src/test/java/com/example/config/TestConfig.java
src/test/java/com/example/tests/BaseTest.java
src/test/java/com/example/tests/ExampleTest.java
```
