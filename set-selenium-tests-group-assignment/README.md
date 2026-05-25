# FreshRSS Automated Selenium Test Suite

This repository contains a comprehensive automated test suite for the **FreshRSS** RSS aggregator. The project is built using **Java**, **JUnit 4**, and **Selenium WebDriver**, managed by the **Gradle** build system.

## Project Overview

The objective of this project is to validate both the functional and non-functional requirements of a locally hosted FreshRSS instance. The suite is organized into 8 distinct test classes to ensure modularity and ease of maintenance within a collaborative group environment.

### Core Architecture
- **BaseTest.java**: The foundation of the suite. It handles WebDriver initialization (Chrome), window maximization, implicit waits, and the final driver teardown. All test classes inherit from this base to ensure consistency.
- **Idempotency**: Tests that modify state (like adding feeds or importing OPMLs) include automated cleanup logic in their `finally` blocks. This ensures the test suite can be run repeatedly without manual database resets.

## Test Case Distribution

| Member | Test ID | Category | Description | Target Class |
| :--- | :--- | :--- | :--- | :--- |
| **Member 1** | Test 1 | Functional | Validates successful user authentication. | `Test1Login.java` |
| **Member 1** | Test 2 | Performance | Measures dashboard load time (3s threshold). | `Test2DashboardLoad.java` |
| **Member 2** | Test 3 | Functional | Adds a new feed and verifies its appearance. | `Test3AddFeed.java` |
| **Member 2** | Test 4 | Stress | Padded 5MB OPML upload to test data limits. | `Test4MassiveOPML.java` |
| **Member 3** | Test 5 | Functional | Verifies starring and "Mark as Read" toggles. | `Test5ArticleInteraction.java` |
| **Member 3** | Test 6 | Stress | Rapid UI "Click Frenzy" to test AJAX stability. | `Test6RapidUI.java` |
| **Member 4** | Test 7 | Functional | Error handling for malformed/invalid URLs. | `Test7InvalidFeed.java` |
| **Member 4** | Test 8 | Usability | Responsive design check via mobile resizing. | `Test8MobileLayout.java` |

## Getting Started

### Prerequisites
- **JDK 21** or later.
- **Google Chrome** browser.
- **FreshRSS** running locally at `http://localhost:8080`.

### Execution
To run the entire test suite and generate a report:
```bash
./gradlew clean test
```

### Viewing Reports
Detailed HTML reports (including stack traces for any failures) are automatically generated at:
`build/reports/tests/test/index.html`

## Technical Findings
- **Partial Commit Vulnerability:** During Test 4 (Massive OPML), it was discovered that FreshRSS may partially commit data to the database even if the HTTP request times out, indicating a lack of database transaction atomicity.
- **Mobile Responsiveness:** Test 8 confirmed that FreshRSS utilizes CSS Media Queries effectively, with the navigation sidebar correctly collapsing into a hamburger menu at a 375px width.
