# CMPE3008/5000 - Software Engineering Testing
## Software Design Assignment 1: Testing Report

**Group ID:** [Insert Group ID]  
**System Under Test:** FreshRSS (Local Docker Instance)  
**Date:** May 13, 2026  

---

### 1. The System Under Test

**FreshRSS** is a lightweight, self-hosted web-based RSS feed aggregator [1]. It was chosen as our system under test due to its complex web-based UI that relies heavily on asynchronous JavaScript (AJAX) for real-time article updates and feed management. 

Our testing strategy focused on validating the following core characteristics:
*   **Functional Characteristics:** We tested critical user journeys including the core authentication flow (login access), feed management (subscribing to feeds, handling invalid feed URLs), and user interactions with feed articles (e.g., starring/reading items).
*   **Non-Functional Characteristics:** We assessed the system's performance, durability, and usability. This included tracking dashboard loading response times, verifying data size limits through massive payload ingestion (OPML files), conducting stress testing on the UI to detect race conditions during rapid user interactions, and testing mobile usability through viewport constraints [2].

---

### 2. Testing Approach

To construct our test suite, our group utilized a **Hybrid Record-and-Refactor approach**. We initially used the Selenium IDE extension to interact with the locally running FreshRSS instance, generating baseline "record-and-playback" scripts. To improve maintainability and robustness, these scripts were exported to Java code, structured around the JUnit 4 framework, and integrated into a Gradle build environment [3].

Our approach was categorized into two distinct strategies:

**Functional Testing Strategy**
Our four functional tests (Login, Add Feed, Article Interaction, and Invalid Feed) were designed around the principle of "State Isolation." A common pitfall in test automation is state leakage across tests. To prevent false negatives caused by an empty or cluttered database, we implemented an **Idempotent Setup/Teardown pattern** within our test scripts. Each test suite actively seeds the database with required test data before assertions and immediately cleans up the state during a `finally` block or teardown sequence. Furthermore, since FreshRSS uses dynamic ID generation for DOM elements (e.g., `#flux_177...`), we refactored our element locators to rely on predictable generic CSS paths rather than brittle unique IDs. 

**Non-Functional Testing Strategy**
Our non-functional approach examined four separate metrics:
*   **Performance (Load Time):** Using Java's `System.currentTimeMillis()`, we actively timed the delta between authentication submission and the DOM becoming fully interactable, asserting it stayed under a strict 3-second threshold.
*   **Data Limits (Payload Ingestion):** To verify how FreshRSS handles heavy payloads, we designed a 5MB padded OPML feed document. During testing, we discovered a "Partial Commit Bug" where crashing the server with extreme data could corrupt the local database. Our padded file tests payload ceilings safely without breaking the local database schema.
*   **Stress Testing (AJAX Desynchronization):** We implemented a "Click Frenzy" iterative loop that performed rapid toggle actions on the star button of an article to force `StaleElementReferenceExceptions` and verify if rapid asynchronous requests cause backend desynchronization.
*   **Usability (Responsive Rendering):** Using Selenium's `Dimension` class, we constrained the browser instance to 375px wide (typical mobile portrait view) to test CSS media query breakpoints and verify the rendering and interaction of hidden mobile navigation menus.

---

### 3. Predictions for Future Test Failures

While our tests use relative selectors and explicit waits to maintain stability, the following hypothetical changes to the FreshRSS production environment would likely trigger immediate failures:

1.  **CSS/DOM Refactoring:** Because our tests target semantic structure and specific classes to bypass dynamic IDs, any changes to class naming conventions (e.g., developers renaming `.btn-important` to `.btn-primary`) would result in cascading `NoSuchElementException` errors across all our management tests.
2.  **Virtual DOM / AJAX Shifts:** The adoption of aggressive Virtual DOM frameworks (such as Vue or React) would fundamentally alter how elements are injected into the FreshRSS interface. Our current `Thread.sleep` and explicit wait timings would become highly unpredictable, causing a surge of `StaleElementReference` exceptions, forcing a complete refactor toward `FluentWait`.
3.  **Security and API Policies:** The introduction of Multi-Factor Authentication (MFA) or CAPTCHAs would instantly break our automated `BaseTest` login sequence. Furthermore, if FreshRSS implemented rate-limiting endpoints to preserve server resources, our "Click Frenzy" stress test would begin failing, throwing HTTP 429 (Too Many Requests) errors instead of testing AJAX synchronization.

---

### 4. Group Member Contributions

As per the CMPE3008/5000 assignment specifications, the development of the eight tests (4 Functional, 4 Non-Functional) and the related documentation was distributed equitably:

*   **Dinil (Group Member 1):** Configured the base Gradle testing framework, managed the `BaseTest.java` architecture, and implemented the Core Authentication Functional Test (`Test1Login`) and Feed Management Functional Test (`Test3AddFeed`).
*   **Sasmitha (Group Member 2):** Designed the non-functional AJAX Stress Test (`Test6RapidUI`) and implemented the negative input Functional Test (`Test7InvalidFeed`).
*   **Devnitha (Group Member 3):** Developed the non-functional Performance Load Test (`Test2DashboardLoad`) and implemented the Feed Article Interaction Functional Test (`Test5ArticleInteraction`).
*   **Sanuda (Group Member 4):** Engineered the non-functional Payload Data Limits Test (`Test4MassiveOPML`) and designed the non-functional Mobile Usability Test (`Test8MobileLayout`).

---

### 5. References

[1] FreshRSS Community, "FreshRSS: A free, self-hostable aggregator," *GitHub*, 2026. [Online]. Available: https://github.com/FreshRSS/FreshRSS  
[2] "Selenium Documentation," *SeleniumHQ*, 2026. [Online]. Available: https://www.selenium.dev/documentation/  
[3] "JUnit 4," *JUnit*, 2026. [Online]. Available: https://junit.org/junit4/