# Hybridfw – Selenium Hybrid Framework

## 📌 Project Overview

This repository contains a **Hybrid Test Automation Framework** built using **Selenium WebDriver, TestNG, and Maven**.  
It follows a **Hybrid automation framework design** combining both **Data-Driven** and **Keyword-Driven** testing approaches along with **Page Object Model (POM)** for structured and maintainable test suites.

> Hybrid framework enhances flexibility and reusability by separating test logic, data, and keywords.

---

## 🛠 Tech Stack

- **Selenium WebDriver**
- **Java**
- **TestNG**
- **Maven**
- **Excel (Apache POI) for data-driven testing**
- **Page Object Model (POM)**
- **Logs, Reports, Screenshots**
- **Optional CI/CD integration with Jenkins**

---

## 📁 Project Structure

```text
Hybridfw/
├── .settings/
├── logs/
├── reports/
├── screenshots/
├── src/
│   ├── main/java/
│   │   └── (page objects, utilities)
│   ├── test/java/
│   │   └── (test scripts)
├── testdata/
│   └── testdata.xlsx
├── pom.xml
├── cross.xml
├── final.xml
├── master.xml
└── test-output/
```

📊 Key Features:

Hybrid Framework Implementation – Combines Data-Driven and Keyword-Driven approaches

Excel Based Test Data Management

Page Object Model (POM) for maintainable code structure

TestNG Integration with parallel/test grouping support

Logging and Screenshot on Failure

Modular and reusable utility functions

Maven build for easy execution

Supports multi-browser execution

📌 How to Run

Prerequisites

✔ Java JDK installed

✔ Maven installed

✔ Chrome/Firefox/WebDriver binaries configured

✔ Excel data present in testdata/testdata.xlsx

📊 Reporting

After test execution:

✔ HTML / TestNG reports are generated under:

test-output/

✔ Screenshots for failed tests are captured in:

screenshots/

✔ Logs generated in:

logs/

🧠 Benefits of Hybrid Framework

Easy to add/modify test cases without code changes

Business-friendly test data in Excel

Reduced code duplication and improved reusability

Seamless integration with CI/CD tools like Jenkins

Learn more about hybrid frameworks:

Hybrid driven combines data & keyword driven concepts to provide flexibility and maintainability.

👤 Author

Vivek M R Automation Test Engineer
