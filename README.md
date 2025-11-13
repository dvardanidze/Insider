# Insider Career Portal Test Automation

Automated test suite for testing Insider's career portal job filtering functionality using Selenium WebDriver, TestNG,
and Allure reporting.

## Overview

This project contains automated tests for the Insider career portal, specifically testing job filtering functionality
for Quality Assurance positions by location and department.

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Chrome browser (latest version)

## Setup

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd Insider
   ```

2. Install dependencies:
   ```bash
   mvn clean install
   ```

3. Configure test settings in `src/main/resources/config.properties`:
   ```properties
   base-insider-url=https://useinsider.com
   resolution=70
   default-wait-time=10
   max-wait-time=30
   ```

## Running Tests

### Run all tests using Maven:

```bash
mvn test
```

### Run tests and generate Allure report:

```bash
mvn test
mvn allure:serve
```

### Run tests using TestNG XML:

```bash
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

## Project Structure

```
Insider/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── app/
│   │   │   │   ├── component/     # Page component classes
│   │   │   │   └── page/          # Page object classes
│   │   │   └── utils/             # Utility classes (Browser, BaseTest, etc.)
│   │   └── resources/
│   │       └── config.properties   # Configuration file
│   └── test/
│       └── java/
│           ├── steps/              # Step definition classes
│           └── jobFilteringTest/   # Test classes
├── testng.xml                      # TestNG suite configuration
└── pom.xml                         # Maven configuration
```

## Technologies

- **Selenium WebDriver 4.29.0** - Browser automation
- **TestNG 7.10.0** - Test framework
- **Allure 2.24.0** - Test reporting
- **Lombok 1.18.36** - Code simplification
- **WebDriverManager 6.1.0** - WebDriver management
- **Maven** - Build and dependency management

## Features

- Page Object Model (POM) design pattern
- Allure reporting with screenshots on test failure
- Configurable test settings via properties file
- Automatic WebDriver management
- Fluent interface for test steps

## Test Reports

After running tests, generate and view Allure reports:

```bash
mvn allure:serve
```

The report will open in your default browser showing:

- Test execution results
- Step-by-step test execution
- Screenshots on failures
- Test duration and status

## Configuration

Edit `src/main/resources/config.properties` to modify:

- Base URL
- Browser zoom percentage
- Wait timeouts
- Other test settings

## Notes

- Screenshots are automatically captured on test failures
- Tests use Chrome browser by default
- Browser is automatically managed by WebDriverManager
