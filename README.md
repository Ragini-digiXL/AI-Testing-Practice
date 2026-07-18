# Restful Booker API Testing Framework

This folder contains a Rest Assured API test framework for the Restful Booker API and a companion Python Playwright API validation script.

## Contents
- `Test_Plan.md` — QA test plan for the Restful Booker API
- `pom.xml` — Maven project configuration for Rest Assured and TestNG
- `testng.xml` — TestNG suite definition for automated execution
- `restfulbooker_test_cases.csv` — CSV QA test case matrix for Restful Booker endpoints
- `.github/workflows/ci.yml` — GitHub Actions CI workflow for Java and Python validation
- `src/test/java/com/restfulbooker` — Java test classes and API model
- `playwright_api_test.py` — Python Playwright API script for cross-checking responses

## How to run
### Java Rest Assured
1. Install JDK 11 or later.
2. Run `mvn test` from this folder.
3. Review TestNG reports in `target/surefire-reports`.

### Python Playwright
1. Install Python 3.9+.
2. Install Playwright with `pip install playwright` and `playwright install`.
3. Run `python playwright_api_test.py`.
