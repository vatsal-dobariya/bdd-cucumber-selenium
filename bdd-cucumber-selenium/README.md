# BDD Cucumber Selenium Framework

![CI](https://github.com/vatsal-dobariya/bdd-cucumber-selenium/actions/workflows/ci.yml/badge.svg)
![Java](https://img.shields.io/badge/Java-11-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.18-green)
![Cucumber](https://img.shields.io/badge/Cucumber-7.16-brightgreen)

A **Behavior-Driven Development (BDD)** test automation framework using Cucumber, Selenium WebDriver, and Java. Feature files are written in plain English (Gherkin), making test scenarios readable by both technical and non-technical stakeholders.

---

## 🏗️ Framework Architecture

```
bdd-cucumber-selenium/
├── src/test/
│   ├── java/com/vatsal/
│   │   ├── hooks/
│   │   │   └── Hooks.java             # Before/After hooks + screenshot on failure
│   │   ├── pages/
│   │   │   ├── LoginPage.java         # Login page POM
│   │   │   └── InventoryPage.java     # Products/inventory page POM
│   │   ├── runners/
│   │   │   └── TestRunner.java        # Cucumber JUnit runner
│   │   ├── steps/
│   │   │   ├── LoginSteps.java        # Step definitions for Login
│   │   │   └── InventorySteps.java    # Step definitions for Inventory
│   │   └── utils/
│   │       └── DriverManager.java     # Thread-safe WebDriver factory
│   └── resources/features/
│       ├── login.feature              # Login scenarios in Gherkin
│       └── inventory.feature          # Inventory/cart scenarios in Gherkin
└── .github/workflows/ci.yml           # GitHub Actions CI pipeline
```

---

## 📄 Sample Feature File

```gherkin
@Smoke @ValidLogin
Scenario: Successful login with valid credentials
  Given I am on the Sauce Demo login page
  When I enter username "standard_user" and password "secret_sauce"
  And I click the login button
  Then I should be redirected to the Products dashboard
  And the page title should be "Products"
```

---

## ✅ Test Coverage

| Feature         | Scenarios                                                          |
|-----------------|--------------------------------------------------------------------|
| Login           | Valid login, Invalid credentials, Locked-out user, Empty fields, Logout |
| Inventory       | Product count, Product names, Product prices, Add to cart, Remove from cart |

---

## 🏷️ Tags

| Tag          | Purpose                          |
|--------------|----------------------------------|
| `@Smoke`     | Critical path tests              |
| `@Regression`| Full regression suite            |
| `@Login`     | Login feature only               |
| `@Inventory` | Inventory feature only           |

---

## 🚀 Getting Started

### Prerequisites
- Java 11+
- Maven 3.8+
- Google Chrome (latest)

### Run All Tests
```bash
mvn clean test
```

### Run Only Smoke Tests
```bash
mvn clean test -Dcucumber.filter.tags="@Smoke"
```

### Run in Headless Mode (CI)
```bash
mvn clean test -Dheadless=true
```

### Run Specific Tag
```bash
mvn clean test -Dcucumber.filter.tags="@Login and @Regression"
```

---

## 📊 Reports

After test execution, HTML reports are generated at:
```
target/cucumber-reports/cucumber.html
```

---

## 🔄 CI/CD

This project uses **GitHub Actions** for continuous integration. The pipeline supports:
- Manual tag selection via `workflow_dispatch`
- Automatic runs on push/PR to `main`
- Cucumber HTML/JSON/XML report upload as build artifacts
- Screenshot capture on test failure (attached to Cucumber report)

---

## 🧰 Tech Stack

| Tool              | Purpose                           |
|-------------------|-----------------------------------|
| Selenium WebDriver 4 | Browser automation             |
| Cucumber 7        | BDD framework (Gherkin)           |
| JUnit 4           | Test runner                       |
| WebDriverManager  | Automatic browser driver setup    |
| Maven             | Build & dependency management     |
| GitHub Actions    | CI/CD pipeline                    |

---

## 👤 Author

**Vatsal Dobariya** — QA Lead | 7+ years in Software Quality Engineering  
🔗 [LinkedIn](https://www.linkedin.com/in/vatsal-dobariya/) | 🌐 [Portfolio](https://vatsal-dobariya.github.io/vatsal-portfolio/)
