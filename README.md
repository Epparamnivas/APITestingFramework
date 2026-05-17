# API & Database Testing Framework

Professional end-to-end API automation testing framework built using REST Assured, TestNG, Spring Boot, MySQL, JDBC, Extent Reports, and GitHub Actions.

This project demonstrates real-world API automation testing practices including CRUD testing, schema validation, negative testing, database validation, reusable utilities, reporting, logging, and CI/CD execution.

---

# Project Overview

This framework automates REST API testing for a User Management system developed using Spring Boot.

The framework validates:
- API functionality
- Request and response validation
- Database data consistency
- Negative scenarios
- JSON response schema
- Dynamic test data handling
- Automated reporting
- CI/CD pipeline execution

The framework follows modular and reusable automation design principles commonly used in enterprise QA automation projects.

---

# Framework Features

## API Testing
- Create User API
- Get User API
- Update User API
- Patch User API
- Delete User API

## Assertions & Validation
- Response status code validation
- Response body validation
- Header validation
- Response time validation
- JSON schema validation

## Advanced Negative Testing
- Invalid email validation
- Missing mandatory field validation
- Invalid age validation
- Invalid JSON validation
- Invalid user ID validation

## Database Validation
- Validate API-created data in MySQL database
- JDBC integration
- End-to-end API → DB verification

## Test Data Management
- Dynamic test data creation
- Automated cleanup utilities
- Reusable database cleanup methods

## Framework Design
- Config-driven framework
- Reusable Request Specification
- POJO request payload model
- Data-driven testing using TestNG DataProvider
- Logging utilities

## Reporting & Monitoring
- Extent HTML Reports
- Request & response logging
- Test execution summary
- Failure stack traces

## CI/CD Integration
- GitHub Actions integration
- Automated execution on push/pull request
- Automated report artifact upload

---

# Tech Stack

| Tool / Technology | Purpose |
|------------------|----------|
| Java | Programming Language |
| REST Assured | API Automation |
| TestNG | Test Framework |
| Spring Boot | Backend REST API |
| MySQL | Database |
| JDBC | Database Validation |
| Maven | Dependency Management |
| Extent Reports | HTML Reporting |
| GitHub Actions | CI/CD |
| JSON Schema Validator | Schema Validation |

---

# Project Architecture

```text
src
 ├── main
 │    └── java/com/example/crud
 │         ├── User.java
 │         ├── UserController.java
 │         ├── UserRepository.java
 │         └── CrudDemoApplication.java
 │
 ├── test
 │    ├── java
 │    │    ├── tests
 │    │    │    ├── UserApiTest.java
 │    │    │    └── UserDatabaseValidationTest.java
 │    │    │
 │    │    ├── utils
 │    │    │    ├── RequestSpec.java
 │    │    │    └── CustomLogger.java
 │    │    │
 │    │    ├── database
 │    │    │    ├── DBConnection.java
 │    │    │    └── DBUtils.java
 │    │    │
 │    │    ├── listeners
 │    │    │    └── ExtentReportListener.java
 │    │    │
 │    │    ├── models
 │    │    │    └── UserPayload.java
 │    │    │
 │    │    └── config
 │    │         └── ConfigReader.java
 │    │
 │    └── resources
 │         ├── schemas
 │         │    └── user-schema.json
 │         │
 │         └── config.properties
 │
 ├── reports
 │    └── API-Test-Report.html
 │
 ├── .github
 │    └── workflows
 │         └── api-tests.yml
 │
 ├── testng.xml
 ├── pom.xml
 └── README.md
```

---

# Test Coverage

## Positive API Test Cases

### Create User
- Validate user creation
- Validate response data
- Validate response headers
- Validate response time

### Get User
- Validate fetching user by ID
- Validate response structure

### Update User
- Validate full user update using PUT

### Patch User
- Validate partial update using PATCH

### Delete User
- Validate successful deletion
- Validate cleanup verification

---

## Negative API Test Cases

| Scenario | Expected Result |
|----------|----------------|
| Invalid Email | 400 Bad Request |
| Missing Name | 400 Bad Request |
| Invalid Age | 400 Bad Request |
| Invalid JSON | 400 Bad Request |
| Invalid User ID | 404 Not Found |

---

# Schema Validation

JSON schema validation is implemented using:
- REST Assured JSON Schema Validator
- External schema file
- Structure verification
- Required field validation

Example:
- Validate id field type
- Validate required properties
- Validate response structure

---

# Database Validation

Database validation is implemented using JDBC.

Workflow:
1. Create user through API
2. Capture generated user ID
3. Query MySQL database
4. Validate inserted data
5. Cleanup created test data

This demonstrates:
- End-to-end API testing
- API + DB consistency validation
- Real-world QA automation practices

---

# Logging Framework

Custom request logging utility automatically logs:
- HTTP method
- Endpoint URL
- Headers
- Request body
- Response body

Benefits:
- Easier debugging
- Better traceability
- Improved reporting

---

# Extent Reports

Framework generates professional HTML reports using Extent Reports.

Report includes:
- Test execution summary
- Passed tests
- Failed tests
- Exception stack traces
- Execution timeline
- Environment details

Generated report path:

```text
reports/API-Test-Report.html
```

---

# Configuration Management

Framework uses external configuration through:

```text
src/test/resources/config.properties
```

Configurable properties:
- Base URL
- API endpoint
- Database URL
- Database username
- Database password

Benefits:
- No hardcoded values
- Easier environment switching
- Better maintainability

---

# Running the Framework

## Prerequisites

Install:
- Java 21+
- Maven
- MySQL
- Eclipse IDE (recommended)

---

## Step 1: Clone Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

---

## Step 2: Create Database

Open MySQL and run:

```sql
CREATE DATABASE IF NOT EXISTS crud_demo;
```

---

## Step 3: Configure Database

Update:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/crud_demo
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## Step 4: Start Spring Boot Application

Run:

```bash
mvn spring-boot:run
```

OR

In Eclipse:

```text
CrudDemoApplication.java
Right Click → Run As → Java Application
```

Verify API is running:

```text
http://localhost:8080/api/users
```

---

## Step 5: Run Test Suite

### Using Maven

```bash
mvn clean test
```

### Using Eclipse

```text
testng.xml
Right Click → Run As → TestNG Suite
```

---

## Step 6: Open Test Report

Open generated report:

```text
reports/API-Test-Report.html
```

---

# GitHub Actions CI/CD

GitHub Actions workflow automatically:
- Starts MySQL container
- Runs Spring Boot application
- Executes TestNG suite
- Uploads Extent Report

Workflow triggers:
- Push to main branch
- Pull requests
- Manual workflow dispatch

Workflow file:

```text
.github/workflows/api-tests.yml
```

---

# Sample Framework Highlights

- Enterprise-style automation framework
- End-to-end API + Database testing
- Dynamic test data handling
- Reusable utilities
- Config-driven architecture
- Professional HTML reporting
- CI/CD integration
- Advanced validation scenarios

---

# Future Enhancements

Potential future improvements:
- Docker integration
- Parallel execution
- Allure reporting
- Retry analyzer
- API mocking
- OAuth2 authentication
- Performance testing integration
- Jenkins pipeline integration

---

# Author

Ram

QA Automation Engineer
API Testing | Database Testing | REST Assured | TestNG | Java | MySQL

LinkedIn:
https://www.linkedin.com/in/ramnivaseppa/

GitHub:
https://github.com/Epparamnivas