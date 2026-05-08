<div align="center">

# 🚀 Sauce Demo - High-Performance E2E Automation Suite

**An engineered, scalable, and robust End-to-End automation framework for the [Sauce Demo](https://www.saucedemo.com/) ecosystem.**

[![Python](https://img.shields.io/badge/Python-3.9+-3776AB?style=for-the-badge&logo=python&logoColor=white)](https://www.python.org/)
[![Selenium](https://img.shields.io/badge/Selenium-WebDriver-43B02A?style=for-the-badge&logo=selenium&logoColor=white)](https://www.selenium.dev/)
[![Pytest](https://img.shields.io/badge/Pytest-Testing-0A9EDC?style=for-the-badge&logo=pytest&logoColor=white)](https://docs.pytest.org/)
[![WSL](https://img.shields.io/badge/Platform-WSL_Ubuntu-E95420?style=for-the-badge&logo=ubuntu&logoColor=white)]()

---

**Built with a focus on execution speed, reliability, and modularity.** *Optimized for clean-code enthusiasts and performance-driven developers.*

</div>

## 📑 Overview

This repository hosts a sophisticated E2E test automation suite designed for the **Swag Labs (Sauce Demo)** web application. Leveraging the **Page Object Model (POM)** architectural pattern, the framework ensures high maintainability and reduces code duplication.

Whether you are running tests on a local machine or within a **WSL/Linux** environment, this project provides a seamless, zero-config execution experience.

## ✨ Key Features

- 🏗️ **Architectural Excellence:** Fully implemented Page Object Model (POM) for clean separation of concerns.
- ⚡ **Optimized Latency:** Utilizes dynamic waits and explicit synchronization to eliminate "flaky" tests and maximize execution speed.
- 🧪 **Comprehensive Coverage:** Validates critical paths including authentication, inventory management, and the checkout workflow.
- 📊 **Rich Reporting:** Integrated with Pytest for detailed terminal logging and compatible with Allure for visual analytics.
- 🐧 **Environment Ready:** Fully tested and optimized for **WSL (Ubuntu)** on high-performance hardware.

## 🛠️ Tech Stack

- **Core:** [Python](https://www.python.org/)
- **Driver:** [Selenium WebDriver](https://www.selenium.dev/)
- **Framework:** [Pytest](https://docs.pytest.org/)
- **Pattern:** Page Object Model (POM)
- **Environment:** WSL / Linux / Windows

## 📂 Project Architecture

## 📂 Project Architecture

```text
Sauce-Demo-Test/
├── src/test/
│   ├── java/                       # Java source code
│   │   ├── hooks/                  # Global setup and teardown (Cucumber Hooks)
│   │   │   └── Hooks.java
│   │   ├── runner/                 # Test execution runner class
│   │   │   └── TestRunner.java
│   │   ├── steps/                  # Step definitions matching feature files
│   │   │   ├── CartSteps.java
│   │   │   ├── CheckoutSteps.java
│   │   │   ├── Hooks.java
│   │   │   └── InventorySteps.java
│   │   └── support/                # State management and context sharing
│   │       └── TestContext.java
│   └── resources/                  # Non-Java resources
│       └── features/               # BDD Cucumber feature files (.feature)
│           ├── cart.feature
│           ├── checkout.feature
│           └── inventory.feature
├── target/                         # Maven build output and test reports
│   ├── cucumber-report-html/       # Generated HTML reports
│   ├── surefire-reports/           # Maven Surefire plugin reports
│   └── cucumber.json               # JSON report for integrations
├── .gitignore                      # Ignored files and directories
└── pom.xml                         # Maven dependencies and configuration
