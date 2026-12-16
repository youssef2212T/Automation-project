# AutomationExercise – UI Test Automation (Selenium + TestNG + Allure)

26 automated test cases for https://automationexercise.com (the official list at /test_cases).

## Project structure

```
src/main/java
  framework/   config (ConfigReader), driver (DriverFactory), actions (ElementActions - our Selenium wrapper)
  pages/       Page Object Model
  models/      User, Product, PaymentCard ... (mapped from JSON)
  utils/       TestData, JsonDataReader, UserApiClient, AllureHelper, FileUtils
src/test/java
  context/          TestContext (state shared inside one scenario)
  hooks/            Hooks (start/stop browser, screenshot on failure, cleanup)
  flows/            UserFlows (reusable registration flow)
  stepdefinitions/  Gherkin sentences -> Java
  runners/          one TestNG/Cucumber runner per feature file
src/test/resources
  features/         6 .feature files = 26 scenarios (TC01 - TC26)
  testdata/*.json   all test data
  config.properties base URL, browser, headless, timeouts
testng.xml          master suite (runs the six runners)
```

See CUCUMBER_GUIDE.md for a step-by-step explanation of the Cucumber setup.

## How to run

```bash
mvn clean test                          # runs testng.xml -> results in target/allure-results
mvn allure:serve                        # opens the Allure report in your browser
mvn allure:report                       # generates target/site/allure-maven-plugin/index.html
```

Other browsers / headless (any config.properties value can be overridden):

```bash
mvn clean test -Dbrowser=chrome
mvn clean test -Dbrowser=edge -Dheadless=true
```

Requires JDK 21+, Maven, and the chosen browser installed (Selenium Manager downloads the driver).
Always run `mvn clean` first so old results do not mix into the report.

## Allure report

`mvn clean test` runs the suite and generates the report automatically
(`target/site/allure-maven-plugin`). Open it with `mvn allure:serve`
(do not double-click index.html - browsers block its data files).

Bug reports are in `BugReports/`.

## Requirement checklist

| Requirement | Where |
|---|---|
| 26 test cases | `features/*.feature` - TC01 ... TC26 (scenario names match the site's numbering) |
| Selenium + TestNG | step definitions, runners, `testng.xml` |
| Allure report w/ hierarchy | Allure Cucumber plugin (Feature > Scenario > Gherkin steps) + `@Step` in pages |
| Test data from JSON | `testdata/*.json` via `utils/TestData` |
| TestNG XML | `testng.xml` |
| Page Object Model | `pages/` |
| Own Selenium framework | `framework/` (`ElementActions`, `DriverFactory`) |
| Pages / Tests / Utils separated | `pages`, `tests`, `utils` + `framework` |

## Design notes

* Each test is independent: own browser, own unique user (`qa.autotest.<timestamp>@example.com`).
  Users needed as a precondition are created through the site's REST API (falls back to the UI).
* No `Thread.sleep` in UI code – everything uses explicit waits.
* Ad overlays (Google ads / `#google_vignette`) are removed by `ElementActions` before interactions,
  so no browser extension is required. Optionally set `adblock.extension.path` (Firefox) to use uBlock.
