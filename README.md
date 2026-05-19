# 🧪 SauceDemo Selenium Automation Framework

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://adoptopenjdk.net/)
[![Selenium](https://img.shields.io/badge/Selenium-4.18-green.svg)](https://www.selenium.dev/)
[![Cucumber](https://img.shields.io/badge/Cucumber-7.15-brightgreen.svg)](https://cucumber.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.9-blue.svg)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Maven-3.8+-red.svg)](https://maven.apache.org/)

An **industry-level** test automation framework for [SauceDemo](https://www.saucedemo.com/) using **Selenium 4**, **Cucumber 7**, **TestNG**, and **Java 11+**. Covers all pages, all scenarios, parallel execution, reporting, and CI/CD integration.

---

## 📁 Project Structure

```
SauceDemoFramework/
├── src/
│   ├── main/java/
│   │   ├── config/          → ConfigReader (reads config.properties)
│   │   ├── constants/       → AppConstants (URLs, messages, timeouts)
│   │   ├── drivers/         → DriverManager (ThreadLocal WebDriver)
│   │   ├── enums/           → BrowserType, SortOrder, UserType
│   │   ├── exceptions/      → Custom exceptions
│   │   ├── listeners/       → TestNGListener, RetryAnalyzer
│   │   ├── pages/           → Page Object Model classes
│   │   └── utils/           → ScreenshotUtils, WaitUtils, ExcelUtils, etc.
│   └── test/
│       ├── java/
│       │   ├── hooks/        → Cucumber Hooks + TestContext (DI)
│       │   ├── runners/      → TestRunner, SmokeTestRunner, FailedTestRunner
│       │   └── stepDefinitions/ → LoginSteps, InventorySteps, CartSteps, etc.
│       └── resources/
│           ├── features/     → Cucumber .feature files
│           ├── config/       → config.properties, extent-config.xml
│           ├── testdata/     → testdata.json, TestData.xlsx
│           ├── extent.properties
│           └── log4j2.xml
├── pom.xml
├── testng.xml
├── testng-smoke.xml
└── README.md
```

---

## 🔧 Tech Stack

| Tool              | Version  | Purpose                          |
|-------------------|----------|----------------------------------|
| Java              | 11+      | Programming language             |
| Selenium WebDriver| 4.18.1   | Browser automation               |
| Cucumber          | 7.15.0   | BDD framework (Gherkin)          |
| TestNG            | 7.9.0    | Test execution & parallel runs   |
| WebDriverManager  | 5.7.0    | Auto browser driver management   |
| Extent Reports    | 5.1.1    | HTML test reports                |
| Allure            | 2.25.0   | Advanced reporting (optional)    |
| Log4j2            | 2.22.1   | Logging                          |
| Apache POI        | 5.2.5    | Excel data-driven testing        |
| Jackson           | 2.16.1   | JSON test data handling          |
| Java Faker        | 1.0.2    | Dynamic test data generation     |
| PicoContainer     | 7.15.0   | Dependency injection for steps   |

---

## 🚀 Getting Started

### Prerequisites

- Java JDK 11 or higher
- Apache Maven 3.8+
- Eclipse IDE (or IntelliJ IDEA)
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/SauceDemoFramework.git
cd SauceDemoFramework
```

### 2. Import into Eclipse

1. Open Eclipse → **File → Import → Maven → Existing Maven Projects**
2. Browse to the cloned folder
3. Select `pom.xml` → **Finish**
4. Right-click project → **Maven → Update Project** (Alt+F5)

### 3. Run Tests

#### Via Maven (Command Line)

```bash
# Run all regression tests
mvn test

# Run only smoke tests
mvn test -Dtest=SmokeTestRunner

# Run specific tag
mvn test -Dcucumber.filter.tags="@login"
mvn test -Dcucumber.filter.tags="@e2e"
mvn test -Dcucumber.filter.tags="@checkout"
mvn test -Dcucumber.filter.tags="@smoke"

# Run with different browser
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge

# Run headless
mvn test -Dheadless=true

# Run failed tests only
mvn test -Dtest=FailedTestRunner

# Generate Allure report
mvn allure:serve
```

#### Via Eclipse

1. Right-click `testng.xml` → **Run As → TestNG Suite**
2. Right-click `TestRunner.java` → **Run As → TestNG Test**
3. Right-click any `.feature` file → **Run As → Cucumber Feature**

---

## 📄 Configuration

Edit `src/test/resources/config/config.properties`:

```properties
browser=chrome           # chrome | firefox | edge | safari
headless=false           # true for CI/CD
implicit.wait=10
explicit.wait=20
screenshot.on.failure=true
max.retry.count=1
remote.execution=false   # true for Selenium Grid
grid.url=http://localhost:4444/wd/hub
```

All properties can be overridden via **system properties**:
```bash
mvn test -Dbrowser=firefox -Dheadless=true
```

---

## 🏷️ Tags Reference

| Tag           | Description                        |
|---------------|------------------------------------|
| `@smoke`      | Critical path, fast checks         |
| `@regression` | Full regression suite              |
| `@e2e`        | End-to-end user journeys           |
| `@login`      | Login scenarios                    |
| `@inventory`  | Product listing scenarios          |
| `@cart`       | Shopping cart scenarios            |
| `@checkout`   | Checkout flow scenarios            |
| `@productDetail` | Product detail page scenarios   |
| `@positive`   | Happy path tests                   |
| `@negative`   | Error/validation tests             |
| `@sorting`    | Product sorting scenarios          |
| `@logout`     | Logout scenarios                   |
| `@ui`         | UI element visibility tests        |

---

## 📊 Reports

After test execution, reports are generated in the `reports/` folder:

| Report Type        | Location                                    |
|--------------------|---------------------------------------------|
| Extent HTML        | `reports/ExtentReport_<timestamp>.html`     |
| Spark Report       | `reports/SparkReport/index.html`            |
| Cucumber HTML      | `reports/cucumber-html-report/index.html`   |
| Cucumber JSON      | `reports/cucumber-json-report/cucumber.json`|
| Allure             | Run `mvn allure:serve`                      |

---

## 🔄 Framework Features

### ✅ Core Concepts Covered

- **Page Object Model (POM)** with `BasePage`
- **PageFactory** with `@FindBy` annotations
- **ThreadLocal WebDriver** for parallel execution
- **Cucumber BDD** with Gherkin syntax
- **Dependency Injection** via PicoContainer
- **Explicit + Fluent Waits** (no Thread.sleep in tests)
- **Data-Driven Testing** (Excel, JSON, Scenario Outline)
- **Parallel Execution** (TestNG + DataProvider)
- **Screenshot on Failure** (Base64 embedded in reports)
- **Retry Mechanism** for flaky tests
- **Custom Listeners** (TestNG ITestListener, ISuiteListener)
- **Log4j2 Logging** (console + rolling file)
- **Extent Reports** with dark theme + screenshots
- **Allure Reports** integration
- **WebDriverManager** (no manual driver setup)
- **Multi-browser** (Chrome, Firefox, Edge, Safari)
- **Remote Grid** support (Selenium Grid / BrowserStack)
- **Custom Exceptions**
- **JavaFaker** for dynamic test data
- **Enum-based** config (BrowserType, SortOrder, UserType)
- **Constants class** for all static values
- **Rerun failed tests** via `FailedTestRunner`
- **Multiple runners** (Regression, Smoke, Failed)
- **CI/CD ready** (system property overrides)

### 📄 Pages Covered

| Page                  | Class                    |
|-----------------------|--------------------------|
| Login                 | `LoginPage`              |
| Inventory / Products  | `InventoryPage`          |
| Product Detail        | `ProductDetailPage`      |
| Shopping Cart         | `CartPage`               |
| Checkout Info         | `CheckoutInfoPage`       |
| Checkout Overview     | `CheckoutOverviewPage`   |
| Checkout Complete     | `CheckoutCompletePage`   |

---

## 🔁 CI/CD Integration (GitHub Actions)

Create `.github/workflows/test.yml`:

```yaml
name: Selenium Tests

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]
  schedule:
    - cron: '0 6 * * *'   # Daily at 6 AM

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          java-version: '11'
          distribution: 'temurin'
      - name: Run Tests
        run: mvn test -Dheadless=true -Dbrowser=chrome
      - name: Upload Reports
        uses: actions/upload-artifact@v4
        if: always()
        with:
          name: test-reports
          path: reports/
```

---

## 📤 Push to GitHub

```bash
git init
git add .
git commit -m "Initial commit: Industry-level Selenium Cucumber TestNG framework"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/SauceDemoFramework.git
git push -u origin main
```

---

## 👤 Author

**QA Automation Engineer**
- Framework: Selenium 4 + Cucumber 7 + TestNG
- Application: [SauceDemo](https://www.saucedemo.com/)

---

## 📝 License

This project is for educational and demonstration purposes.
