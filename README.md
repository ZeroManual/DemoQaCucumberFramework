# DemoQA Cucumber BDD Framework

A senior-level Selenium Java Cucumber TestNG framework built for practicing BDD concepts from beginner to advanced level using https://demoqa.com.

## Tech Stack

- Java 17
- Maven
- Selenium Java 4.45.0
- Cucumber JVM 7.34.4
- TestNG 7.12.0
- WebDriverManager 6.3.4
- ExtentReports Cucumber 7 Adapter 1.14.0

## Project Structure

```text
src/test/java/com/demoqa
├── context          # Scenario-level shared data
├── factory          # Thread-safe WebDriver lifecycle
├── hooks            # Before/After scenario setup, screenshots, teardown
├── pages            # Page Object Model classes
├── runners          # Cucumber TestNG runner
├── stepdefinitions  # Gherkin glue code
└── utils            # Config, waits, JavaScript, screenshots

src/test/resources
├── features         # Gherkin feature files
├── testdata         # Upload/test data files
├── config.properties
├── cucumber.properties
├── extent.properties
└── spark-config.xml
```

## Prerequisites

Install Java 17 and Maven, then verify:

```bash
java -version
mvn -version
```

## Run Tests

Run all scenarios:

```bash
mvn clean test
```

Run smoke scenarios:

```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
```

Run in Chrome headless mode:

```bash
mvn clean test -Dbrowser=chrome -Dheadless=true
```

Run in Edge:

```bash
mvn clean test -Dbrowser=edge
```

Run with parallel DataProvider threads:

```bash
mvn clean test -Dthreads=3
```

## Reports

After execution, open:

- `target/cucumber-reports/cucumber.html`
- `target/extent-reports/SparkReport.html`

Screenshots for failed scenarios are stored under `target/screenshots` and attached to Cucumber/Extent reports.

## Learning Order

1. Run `text_box.feature` to learn basic BDD mapping.
2. Run `practice_form.feature` to learn forms, data tables, upload, dropdowns, and modal assertions.
3. Run `alerts.feature` to learn alert handling and explicit waits.
4. Run `frames.feature` to learn iframe context switching.
5. Run `browser_windows.feature` to learn multi-window handling.
6. Turn on parallel execution and review ThreadLocal WebDriver usage.
7. Add Jenkins/GitHub Actions and publish reports.

## Senior Engineer Rules Used

- No `Thread.sleep`; explicit waits are centralized.
- Page Object Model separates UI interaction from step definitions.
- Hooks own browser lifecycle and failure evidence.
- DriverFactory uses ThreadLocal for parallel safety.
- System properties override config file values.
- Gherkin scenarios use business-readable language and tags.
- Reports are generated in Cucumber HTML, JSON, JUnit XML, and Extent Spark formats.
