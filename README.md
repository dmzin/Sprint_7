# REST API Test Automation — Yandex Scooter

[![Java 11](https://img.shields.io/badge/Java-11-ED8B00?style=flat-square&logo=openjdk)](https://openjdk.org/)
[![JUnit 4](https://img.shields.io/badge/JUnit-4.13.2-25A162?style=flat-square&logo=junit5)](https://junit.org/junit4/)
[![REST Assured](https://img.shields.io/badge/REST%20Assured-5.3.1-64BC4B?style=flat-square)](https://rest-assured.io/)
[![Allure](https://img.shields.io/badge/Allure-2.21.0-EB4D4D?style=flat-square)](https://docs.qameta.io/allure-report/)
[![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?style=flat-square&logo=apache-maven)](https://maven.apache.org/)

Automated REST API test suite for the **Yandex Scooter** training service.

The project validates the main business scenarios of the scooter rental API, including courier management and order processing. It demonstrates a maintainable test architecture based on reusable API step classes, randomized test data generation, parameterized tests, and detailed Allure reporting.

---

# Technologies

- Java 11
- JUnit 4
- REST Assured
- Maven
- Allure Report
- Jackson
- Lombok
- JavaFaker
- Hamcrest

---

# Tested Functionality

### Courier API

- Create courier
- Prevent duplicate courier creation
- Validate required fields
- Login with valid credentials
- Login validation
- Login with invalid credentials
- Delete courier

### Orders API

- Create order
- Create order with different scooter color combinations
- Create order without color
- Retrieve order by track
- Retrieve list of orders
- Accept order
- Cancel order

Both positive and negative scenarios are covered.

---

# Project Architecture

The project follows a layered architecture that separates business logic from test implementation.

```
src
├── main
│   └── java
│       ├── data
│       │   ├── Constants.java
│       │   ├── CourierData.java
│       │   └── OrderData.java
│       │
│       ├── model
│       │   ├── Courier.java
│       │   ├── CourierCredentials.java
│       │   └── Order.java
│       │
│       └── steps
│           ├── CourierSteps.java
│           └── OrderSteps.java
│
└── test
    └── java
        ├── CreateCourierTest.java
        ├── LoginCourierTest.java
        ├── DeleteCourierTest.java
        ├── CreateOrderTest.java
        ├── GetOrdersTest.java
        ├── GetOrderByTrackTest.java
        └── AcceptOrderTest.java
```

## Architecture Highlights

### Step Layer

All HTTP interactions are encapsulated inside dedicated Step classes.

This keeps test methods concise while avoiding duplicated request logic.

### Data Factory

Test data is generated through dedicated factory classes.

Randomized values created with **JavaFaker** ensure independent test execution and eliminate conflicts between runs.

### Model Layer

Request bodies are represented by POJO classes using Lombok annotations.

Jackson automatically serializes and deserializes JSON payloads.

### Independent Tests

Every test creates its own resources before execution and removes them afterwards.

No test depends on another.

---

# Key Features

- REST Assured request specifications
- Reusable API Step classes
- Factory pattern for test data generation
- Parameterized order creation tests
- Randomized data using JavaFaker
- Automatic cleanup after each test
- HTTP status code validation
- Response body validation
- Allure step annotations
- Allure request/response attachments
- No hardcoded test users

---

# Test Coverage

### Courier

- successful creation
- duplicate creation
- missing required fields
- successful login
- invalid login
- invalid password
- nonexistent user
- courier deletion

### Orders

- create order with BLACK
- create order with GREY
- create order with both colors
- create order without colors
- retrieve order by track
- retrieve order list
- accept order
- negative validation scenarios

---

# Running Tests

Run the complete test suite

```bash
mvn clean test
```

Generate Allure report

```bash
mvn allure:report
```

Open interactive report

```bash
mvn allure:serve
```

Run a single test class

```bash
mvn test -Dtest=CreateCourierTest
```

---

# What This Project Demonstrates

- REST API automation with REST Assured
- Layered test architecture
- Step Pattern
- Factory Pattern
- Parameterized testing
- Data-driven testing
- JSON serialization with Jackson
- Independent test design
- Automatic resource cleanup
- Allure reporting
- Maven project configuration

---

# Notes

- API endpoints are centralized in `Constants.java`.
- Randomized test data prevents collisions between test executions.
- Order creation tests verify all supported scooter color combinations, including orders without a specified color.
- Every API interaction is annotated with `@Step`, producing detailed Allure reports.
