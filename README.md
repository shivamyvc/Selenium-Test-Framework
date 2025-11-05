# 🔍 Selenium Test Automation Framework (Parallel + ExtentReports + Excel + Grid)  
**Version:** `v0.2`  
*(Second Iteration — Enhanced Stability & Reporting)*

---

## 📌 Overview

This is a **TestNG-based Selenium Automation Framework** designed for executing web tests with **rich reporting**, **data-driven execution**, and **parallel execution** across multiple browsers (Chrome, Firefox, Edge) using **Selenium Grid**.  
It’s engineered for **scalability**, **stability**, and **enterprise-grade reporting**.

---

## ✅ Features

- ✅ **Data-Driven Testing** using Excel
- ✅ **Cross-Browser Support** – Chrome, Firefox, Edge
- ✅ **Parallel Execution** with TestNG
- ✅ **Remote Execution** via Selenium Grid (`RemoteWebDriver`)
- ✅ **Beautiful ExtentReports Integration** with dynamic HTML styling
- ✅ **Custom Verification Utility** for enhanced logging
- ✅ **Test Listeners** for ExtentReport lifecycle and screenshots
- ✅ **Thread-Safe Driver Factory** using `ThreadLocal<WebDriver>`
- ✅ **Automatic Directory Creation** for reports and Excel outputs
- ✅ **PageFactory (AjaxElementLocatorFactory)** for faster, stable UI interaction
- ✅ **Dynamic Test Naming** in Reports based on Excel Test Case ID

---

## 📦 Project Type

This is a **Maven-based Java Automation Framework** optimized for  
**data-driven and parallel testing** using Selenium Grid.  
It follows modular architecture with layers for **driver management**, **test lifecycle**, **listeners**, and **reporting utilities**.

---

## 🔧 Technologies Used

| Technology | Purpose |
|-------------|----------|
| **Java 21** | Programming Language |
| **Selenium 4.31** | Web Automation |
| **TestNG** | Test Orchestration & Parallel Execution |
| **Apache POI** | Excel Data Integration |
| **ExtentReports** | Advanced HTML Reporting |
| **Selenium Grid** | Remote/Parallel Execution |
| **Maven** | Build & Dependency Management |

---

## 🆕 Changelog (v0.2)

| Category | Description |
|-----------|-------------|
| 💠 **ExtentReports Implementation** | Enhanced ExtentReport integration with HTML-styled logs, thread-safe test creation, and detailed failure handling. |
| ⚡ **Performance Tweaks in Extent Listener** | Optimized ExtentTestListener for multi-threaded test execution. Added lazy screenshot capture (only on failure) to improve performance. |
| 📊 **Excel-Based Automation Enhancements** | Smarter Excel data mapping, header synchronization, and automatic folder creation for report paths (`./reports/excel/`). |
| 🧱 **Driver Lifecycle Stability** | Reworked `BaseTest` and `DriverFactory` to ensure isolated driver sessions for parallel tests using `ITestResult.setAttribute()`. |
| 🧩 **PageFactory Integration** | Implemented centralized PageFactory initialization with better element handling and constructor safety. |
| 🧰 **VerificationUtils Upgrade** | Enhanced custom verification points with clean HTML styling in ExtentReports. |
| 🧪 **Error Resilience** | Added fallback handling for `TimeoutException` and `NullPointerException` across listeners and test flows. |

---

## 📁 Folder Highlights

| Folder/File | Description |
|--------------|-------------|
| `base/test/BaseTest.java` | Common setup/teardown logic for tests |
| `com/driver/factory/DriverFactory.java` | Thread-safe WebDriver creation and management |
| `listeners/ExtentTestListener.java` | Handles ExtentReports lifecycle and screenshots |
| `utilities/ExcelReportUtils.java` | Excel-based result logging and report generation |
| `utilities/VerificationUtils.java` | Custom assertions with styled Extent logging |
| `extent/utils/ExtentTestManager.java` | Thread-safe ExtentTest handling |
| `test/web/sample/TestUSer3.java` | Sample test demonstrating Excel-driven execution |

---

## 🧪 Example Test Case

```java
@Test(dataProvider = "excelData")
public void runTest(HashMap<String, String> data) {
    DriverFactory.setDriver(data.get("Browser"));
    WebDriver driver = DriverFactory.getDriver();

    driver.get(data.getOrDefault("URL", "https://www.saucedemo.com/"));

    VerificationUtils VP = new VerificationUtils(ExtentTestManager.getTest());
    VP.verifyEquals(data.get("Expected"), driver.getTitle(), "Verifying Page Title");

    DriverFactory.quitDriver();
}
