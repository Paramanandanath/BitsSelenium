# BitsSelenium - Week 7 Deliverable (Full Working Project)

## What is included
- Maven project with Selenium, TestNG, WebDriverManager, ExtentReports, Log4j2, Commons-IO.
- Config-driven (config.properties) and DriverFactory for multi-browser support.
- Page Object Model for Google and Wikipedia pages.
- Utilities: ConfigReader, WaitUtils, ScreenshotUtil.
- TestNG Listener that captures screenshots on failure and logs to ExtentReports.
- Five functional tests: Google search, Wikipedia navigation, logo validation, form submission, table validation.

## How to run locally
1. Install JDK 11+ and Maven.
2. Ensure Chrome browser is installed. (Firefox/Edge supported too if present.)
3. Unzip project and open terminal in project root.
4. Run: `mvn clean test`
5. After run, check reports:
   - Extent report: `test-output/extent-report.html`
   - Screenshots: `test-output/screenshots/`
   - Logs: `logs/application.log`

## Notes
- WebDriver binaries are managed automatically by WebDriverManager.
- If you want to run tests in another browser, edit `config.properties` => `browser=firefox` or `edge`.
- This project is ready to be imported into IntelliJ/Eclipse as a Maven project.
