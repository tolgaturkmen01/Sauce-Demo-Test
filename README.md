<div align="center">

# 🚀 Sauce Demo - BDD Test Automation Framework

**An enterprise-grade, scalable, and robust Behavior-Driven Development (BDD) automation suite for the [Sauce Demo](https://www.saucedemo.com/) ecosystem.**

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Apache_Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Cucumber](https://img.shields.io/badge/Cucumber-23D96C?style=for-the-badge&logo=cucumber&logoColor=white)](https://cucumber.io/)
[![Selenium](https://img.shields.io/badge/Selenium-WebDriver-43B02A?style=for-the-badge&logo=selenium&logoColor=white)](https://www.selenium.dev/)

---

**Built with a focus on readability, execution speed, and modularity.** *Bridging the gap between technical execution and business requirements.*

</div>

## 📑 Overview

This repository hosts a highly maintainable E2E test automation framework designed for the **Swag Labs (Sauce Demo)** web application. By leveraging **Behavior-Driven Development (BDD)** with Cucumber, the test scenarios are written in plain English (Gherkin syntax), making them easily understandable for both technical and non-technical stakeholders.

Powered by **Java** and managed via **Maven**, this framework ensures a stable, optimized, and seamless execution experience.

## ✨ Key Features

- 🥒 **BDD Approach:** Scenarios written in Gherkin (`.feature` files) for ultimate readability and collaboration.
- 🏗️ **Architectural Excellence:** Clean separation of concerns using Step Definitions, Hooks, and Dependency Injection for state management.
- ⚡ **Optimized Execution:** Intelligent dynamic waits and optimized WebDriver management to reduce test flakiness and execution time.
- 📊 **Rich Reporting:** Automatic generation of comprehensive HTML and JSON reports natively via Cucumber.
- 📦 **Dependency Management:** Streamlined build lifecycle and library management using Apache Maven.

## 🛠️ Tech Stack

- **Language:** Java
- **Build Tool:** Apache Maven
- **BDD Framework:** Cucumber
- **Browser Automation:** Selenium WebDriver
- **Runner:** JUnit / TestNG

## 📂 Project Architecture

```text
Sauce-Demo-Test/
├── src/test/
│   ├── java/                       # Java source code
│   │   ├── hooks/                  # Global setup and teardown (Browser init, etc.)
│   │   │   └── Hooks.java
│   │   ├── runner/                 # Test execution entry point
│   │   │   └── TestRunner.java
│   │   ├── steps/                  # Step definitions binding Gherkin to Java
│   │   │   ├── CartSteps.java
│   │   │   ├── CheckoutSteps.java
│   │   │   └── InventorySteps.java
│   │   └── support/                # State management and context sharing
│   │       └── TestContext.java
│   └── resources/                  # Non-Java resources
│       └── features/               # BDD Gherkin scenarios
│           ├── cart.feature
│           ├── checkout.feature
│           └── inventory.feature
├── target/                         # Compiled classes and reports
│   ├── cucumber-report-html/       # Generated visual HTML reports
│   └── cucumber.json               # Raw JSON report data
├── .gitignore                      # Version control exclusion rules
└── pom.xml                         # Maven dependencies and configurations
