# Simple Hybrid Selenium Framework — OrangeHRM Login Example

A minimal, interview-ready Hybrid Framework (Data-Driven + Keyword-Driven),
built on the Page Object Model (POM), with parallel execution and
ExtentReports HTML reporting.

## Scenario used throughout this framework
Go to the OrangeHRM demo portal and log in:
https://opensource-demo.orangehrmlive.com/web/index.php/auth/login

## Quick Start

1. Extract the ZIP and import into Eclipse / IntelliJ as a **Maven project**
2. Make sure Java 11+ and Maven are installed
3. Open `src/test/resources/config/config.properties` and confirm `browser=chrome`
4. Run:
   - Right-click `src/test/resources/config/testng.xml` → **Run As → TestNG Suite**
   - OR from terminal: `mvn test`
5. Open the generated report: `reports/TestExecutionReport_<timestamp>.html`

## What's inside

| Layer | Purpose | Files |
|---|---|---|
| Page Object Model (POM) | Organizes locators + page actions, one class per page | `pages/LoginPage.java`, `pages/DashboardPage.java`, `base/BasePage.java` |
| Data-Driven | Same test runs once per row of JSON data | `tests/LoginDataDrivenTest.java`, `testdata/loginData.json`, `utils/JsonDataReader.java` |
| Keyword-Driven | Test steps written as plain keywords in JSON, no Java needed | `tests/LoginKeywordTest.java`, `testdata/keywords.json`, `keywords/KeywordEngine.java` |
| Driver/Browser | Opens/closes the browser, supports parallel runs | `driver/DriverManager.java` |
| Reporting | HTML report with pass/fail + screenshot on failure | `reports/ExtentReportManager.java`, `utils/ScreenshotUtil.java` |
| Base class | Lifecycle: open browser → run test → close browser → log to report | `base/BaseTest.java` |

## Parallel execution
Configured in `testng.xml`:
```xml
<suite name="SimpleHybridSuite" parallel="methods" thread-count="2">
```
Both test classes run simultaneously, each in its own browser, thanks to
`ThreadLocal<WebDriver>` in `DriverManager.java`.

See `Framework_Explanation.pdf` for the full interview-ready walkthrough.
