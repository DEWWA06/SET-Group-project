# FreshRSS Group Test Plan

This document outlines the 8 automated test cases to be implemented for the FreshRSS application using Selenium WebDriver. The workload is distributed evenly among 4 members, ensuring each member completes **1 Functional Test** and **1 Non-Functional Test** to demonstrate full competency.

---

## 👤 Member 1 (Authentication & Performance)
**Focus:** Core system access and baseline rendering speeds.

### Test 1: System Login (Functional)
**Description:** Verify that a user can successfully log into the FreshRSS dashboard using valid credentials. The test will navigate to the login page, input the username and password, submit the form, and assert that the dashboard URL or a specific authenticated UI element (like the logout button) is present.

### Test 2: Dashboard Load Time (Non-Functional - Performance)
**Description:** Measure the response time of the system when an authenticated user requests the default dashboard. The test will record the system timestamp immediately before the page request and again once the DOM has fully loaded, asserting that the total elapsed time remains under an acceptable threshold (e.g., 2-3 seconds).

---

## 👤 Member 2 (Feed Management & Data Limits)
**Focus:** Handling external RSS sources and extreme data inputs.

### Test 3: Add Valid RSS Feed (Functional)
**Description:** Verify the system's ability to subscribe to a new content source. The test will navigate to the subscription management area, input a known valid RSS feed URL, submit it, and assert that the feed successfully appears in the user's side navigation panel.

### Test 4: Massive OPML Import (Non-Functional - Data Limits)
**Description:** Test the system's permissible data processing limits by attempting to upload a massive, oversized OPML file (a standard XML format for exporting/importing RSS feed lists). The test will assert how the system handles the extreme data load, ensuring it either processes it successfully or fails gracefully with a timeout/size-limit error rather than crashing the server.

---

## 👤 Member 3 (Article Interaction & System Stress)
**Focus:** Standard reading interactions and rapid UI stability.

### Test 5: Star & Mark as Read (Functional)
**Description:** Verify that a user can interact with individual articles. The test will locate a specific article in the feed, click the "Star/Favourite" toggle, click the "Mark as Read" toggle, and assert that the UI correctly updates the visual state (e.g., the star icon turns solid, and the article title dims).

### Test 6: Rapid UI Interaction (Non-Functional - Stress)
**Description:** Test the stability of the UI and backend synchronization when bombarded with rapid sequential requests. The test will rapidly click the "Star/Favourite" button on a single article 10-20 times in quick succession. It will assert that the browser does not freeze, no JavaScript errors are thrown, and the backend accurately reflects the final state without desyncing.

---

## 👤 Member 4 (Error Handling & Layout Compatibility)
**Focus:** Invalid inputs and responsive design.

### Test 7: Add Invalid Feed URL (Functional)
**Description:** Verify the system's error handling capabilities when presented with bad data. The test will attempt to add a malformed or non-existent URL (e.g., `http://this-is-not-a-real-feed.com/rss`) into the subscription manager and assert that a proper, user-readable error message is displayed instead of a stack trace.

### Test 8: Mobile Layout Rendering (Non-Functional - Usability/Compatibility)
**Description:** Verify the responsive design of the FreshRSS dashboard. The test will force the Selenium WebDriver window to resize to standard mobile dimensions (e.g., 375x812 for iPhone) and assert that the mobile-specific navigation elements (like a hamburger menu) appear and that the main sidebar properly collapses to preserve screen real estate.
