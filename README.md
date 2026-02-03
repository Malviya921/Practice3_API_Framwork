# API Automation Framework

This project is a comprehensive **API Automation Framework** designed to demonstrate end-to-end testing capabilities. It focuses on modularity, scalability, and robust reporting.

### 🚀 Key Features & Concepts
*   **Base Test Architecture**: Implementation of a centralized base class to handle common configurations and reusable components.
*   **Integration Workflow**: Seamlessly connecting multiple API endpoints to create realistic end-to-end testing scenarios.
*   **Data-Driven Testing**: Utilizing external sources (like Excel via [Apache POI](https://poi.apache.org)) to drive test execution with multiple data sets.
*   **Listeners**: Integrated [TestNG Listeners](https://testng.org) for real-time test monitoring and logging.
*   **Retry Logic**: Custom implementation of `IRetryAnalyzer` to automatically re-run failed tests and reduce flakiness.

### 🛠️ Tech Stack
*   **Language**: Java
*   **Testing Framework**: TestNG
*   **API Client**: Rest Assured
*   **Utilities**: Apache POI (Excel) etc.
