# 🤖 Conversational AI Chatbot QA Automation Project

This project demonstrates **end-to-end automation testing** for a **Conversational AI Chatbot** using **Java, Selenium, JUnit, Jira and Postman**.  
It includes **UI testing**, **API response validation**, and **test documentation** (test cases, bug reports, and reports).

## 🧠 Project Overview
The project validates both the **front-end** chatbot interface and the **back-end API responses** using automation tools.

| Test Type | Description |
|-----------|-------------|
|🧪 UI Test | Validates chatbot login page and user interactions using Selenium WebDriver |
| 🌐 API Test | Verifies chatbot API response structure, status codes, and data accuracy using Java + JSON validation |
| 📋 Regression Suite | Combines UI and API tests for full workflow verification |
| 🧾 Reporting | Generates HTML reports for executed test cases |

## ⚙️ Tech Stack
- **Language:** Java (JDK 1.8+)
- **Frameworks:** Selenium, JUnit
- **Build Tool:** Maven
- **API Testing:** Postman, HTTPURLConnection
- **Reporting:** JUnit + HTML report
- **Bug Tracking:** Jira

## 🧩 Folder Structure
ConversationalAIChatbotProject/
│
├── src/main/java/
│ ├── base/ # Base setup for Selenium
│ └── utils/ # ConfigReader & JSONValidator
│
├── src/test/java/
│ └── tests/ # Contains test classes
│ ├── LoginTest.java
│ ├── ChatbotFlowTest.java
│ ├── APIResponseTest.java
│ └── RegressionSuite.java
│
├── src/test/resources/
│ ├── testdata/chatbotResponses.json
│ └── config.properties
│
├── reports/ # HTML test reports
├── pom.xml # Maven dependencies
└── README.md
