# Google Translate – Dynamic API-Based Language Detection Automation

## Project Overview

This project automates the validation of Google Translate's source-language detection functionality using dynamic test data retrieved from a REST API.

The framework fetches multilingual test data from a JSONBin API, parses the JSON response, enters each text into Google Translate, and validates whether the detected source language matches the expected language.

The implementation demonstrates API integration, UI automation, dynamic test data handling, validation, reusable utilities, and automated test execution.

## Assessment Objective

- Retrieve multilingual test data dynamically from a REST API.
- Parse JSON response data using Jackson.
- Automate Google Translate using Selenium WebDriver.
- Validate detected source languages against expected languages.
- Capture screenshots during test execution.
- Generate automated test execution reports using TestNG and Maven.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Selenium WebDriver 4.41.0 | Browser automation |
| TestNG 7.11.0 | Test execution and assertions |
| Apache Maven 3.9.16 | Build and dependency management |
| Jackson 2.20.1 | JSON parsing |
| Java HttpClient | REST API integration |
| Google Chrome | Browser |
| VS Code | Development environment |

## Test Data Source

The framework retrieves test data dynamically from the panel-provided JSONBin API.

**API Endpoint:**

`https://api.jsonbin.io/v3/b/67a8329bad19ca34f8fc9ae7`

The API response contains multilingual records with input text and expected language values.

## Test Scenarios

The framework validates the following language combinations:

| Test Input | Expected Language | Expected Detection |
|---|---|---|
| hello world | English | English Detected |
| como estas | Spanish | Spanish Detected |
| नमस्कार | Hindi | Hindi Detected |

The test data is fetched dynamically from the API rather than being hardcoded into the main language-detection test.

## Framework Architecture

The project follows a modular structure with separate responsibilities for API handling, data models, page interactions, tests, and utilities.

```text
GoogleTranslateAutomation/
│
├── pom.xml
├── README.md
│
└── src/
    └── test/
        └── java/
            ├── api/
            │   ├── JsonBinClient.java
            │   └── JsonBinDataReader.java
            │
            ├── models/
            │   └── TranslationData.java
            │
            ├── pages/
            │   └── GoogleTranslatePage.java
            │
            ├── tests/
            │   ├── JsonBinApiTest.java
            │   ├── GoogleTranslateInspectionTest.java
            │   ├── GoogleTranslateLanguageDetectionTest.java
            │   ├── LanguageComparisonNegativeTest.java
            │   └── ScreenshotUtilTest.java
            │
            └── utils/
                └── ScreenshotUtil.java
```

## Key Implementation Details

### 1. API Integration

- Uses Java HttpClient to send an HTTP GET request.
- Validates the API response status.
- Retrieves JSON response data dynamically.
- Uses Jackson ObjectMapper to deserialize JSON records.

### 2. Page Object Model

The `GoogleTranslatePage` class encapsulates browser interactions, including:

- Opening Google Translate.
- Entering source text.
- Retrieving the entered text.
- Waiting for the detected-language label.
- Retrieving the actual detected language.

### 3. Dynamic Language Validation

The main test retrieves records from the API and iterates through the returned data.

For every record, it:

1. Reads the input text and expected language.
2. Enters the text into Google Translate.
3. Waits for the detected-language label.
4. Compares the actual language against the expected language.
5. Records the validation result.

### 4. Negative Validation

A separate negative test verifies that the framework identifies a mismatch between expected and actual language values.

### 5. Screenshot Utility

The reusable `ScreenshotUtil` class captures browser screenshots and saves them in the project's `screenshots` directory.

Screenshots are captured during the main language-detection test to provide execution evidence.

## Test Execution

### Prerequisites

- Java JDK 25
- Apache Maven 3.9.16
- Google Chrome
- Internet connectivity
- VS Code or another Java IDE

### Clone the Repository

```bash
git clone https://github.com/Jyothi-88/GoogleTranslateAutomation.git
```

### Navigate to the Project

```bash
cd GoogleTranslateAutomation
```

### Execute the Main Language Detection Test

```bash
mvn -Dtest=GoogleTranslateLanguageDetectionTest test
```

### Execute the API Test

```bash
mvn -Dtest=JsonBinApiTest test
```

### Execute the Negative Test

```bash
mvn -Dtest=LanguageComparisonNegativeTest test
```

### Execute the Screenshot Utility Test

```bash
mvn -Dtest=ScreenshotUtilTest test
```

### Execute the Complete Test Suite

```bash
mvn test
```

## Execution Results

The main dynamic API-based language detection test was executed successfully.

- Main API-based language detection test: Passed.
- English, Spanish and Hindi validations: Passed.
- API test: Passed.
- Negative validation test: Passed.
- Screenshot utility test: Passed.
- Complete Maven test suite: BUILD SUCCESS.

Screenshots and TestNG execution reports were generated during validation.

## Evidence

The project generates screenshots for the three language validations:

- `LanguageDetection_English.png`
- `LanguageDetection_Spanish.png`
- `LanguageDetection_Hindi.png`

TestNG reports are generated under:

`target/surefire-reports/`

The execution recording and interview assessment evidence are maintained separately from the source code.

## Skills Demonstrated

- Java programming and object-oriented design
- Selenium WebDriver automation
- Page Object Model
- REST API integration
- Dynamic JSON test data handling
- JSON deserialization using Jackson
- Explicit waits and synchronization
- Positive and negative validation
- TestNG assertions and execution
- Screenshot capture and reporting
- Maven-based test execution

## Author

**Jyothi G M**

Quality Engineering Lead | Functional Testing | UI Automation | API Testing | Java | Selenium | TestNG