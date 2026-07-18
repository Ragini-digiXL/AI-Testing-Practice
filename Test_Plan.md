# Restful Booker API Test Plan

## Purpose
Define the QA strategy, scope, and execution plan for automated testing of the Restful Booker API using Rest Assured and Python Playwright.

## Scope
In scope:
- POST /auth
- GET /booking
- GET /booking/:id
- POST /booking
- PUT /booking/:id
- PATCH /booking/:id
- DELETE /booking/:id
- GET /ping

Out of scope:
- UI automation
- undocumented endpoints
- non-public production data

## Objectives
- Validate API behavior against documented contract.
- Cover positive, negative, and boundary conditions.
- Provide automation for regression and CI execution.
- Use both Java Rest Assured and Python Playwright API validation.

## Test Coverage Approach
1. Functional tests
   - happy path creation, retrieval, update, deletion
   - authentication token generation
   - ping/health endpoint validation
2. Negative tests
   - missing required fields
   - invalid payloads and path values
   - unauthorized modification requests
3. Regression tests
   - repeated create/read/update/delete workflows
   - response schema and status-code consistency
4. Data-driven testing
   - reuse payload templates with variable payload values

## Test Artifacts
- Test cases and expected results
- Automated test suite implemented in Java with Rest Assured
- Python Playwright API script for quick endpoint verification
- Execution reports and logs

## Environment
- Java 11+ and Maven
- TestNG for test execution
- Rest Assured for HTTP request orchestration
- Python 3.9+ and Playwright for API context validation

## Execution
- Java: `mvn test`
- Python: `python playwright_api_test.py`

## Reporting
- TestNG HTML reports via Maven Surefire
- console logs for Python Playwright
- optional Allure or custom report integration if extended later

## Risks and Assumptions
- The framework assumes the Restful Booker API base URL is stable and reachable.
- Failure behavior for undocumented invalid auth requests is not assumed; tests are restricted to documented outcomes.
- API schema changes require updating payload models and assertions.
