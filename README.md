# Java Test Automation Framework: Selenium, REST Assured and TestNG

A Maven-based test automation framework for the [Automation Exercise](https://automationexercise.com) e-commerce website, with **24 automated tests**: 12 UI tests with Selenium WebDriver and 12 API tests with REST Assured.

## What is tested

**UI tests (Selenium WebDriver)**
| Area | Tests |
|---|---|
| Login | Valid login, wrong password error, logout, existing email cannot sign up again |
| Products | Search with 3 data-driven terms (TestNG DataProvider), product details page |
| Cart | Add two products, keep the chosen quantity, remove a product |
| Checkout | End-to-end order placement by a logged-in user |

**API tests (REST Assured)**
| Area | Tests |
|---|---|
| Products and brands | List products and brands, unsupported methods (405) |
| Search | Matching results, missing parameter (400) |
| Accounts | Valid and invalid login (404), missing email (400), unsupported method (405), user details by email, full create → delete → login-fails lifecycle |

## Framework design
- **Page Object Model:** each page has its own class with locators and actions (`pages/`)
- **Hybrid API + UI test data:** UI tests create a fresh user through the API before they run and delete it afterwards, so every run is independent and repeatable
- **Explicit waits** in a shared `BasePage`, with a JavaScript click fallback when an element is covered
- **Data-driven tests** with TestNG `@DataProvider`
- **Screenshots on failure**, saved automatically to `screenshots/`
- **Headless mode** for CI with `-Dheadless=true`
- **GitHub Actions CI** runs the full suite on every push and uploads the reports

## Project structure
src/test/java/com/zeenath/qa/
├── api/ ApiClient, TestUser (reusable API calls and test data)
├── base/ BaseTest (browser setup, screenshots on failure)
├── pages/ Page objects (Login, Products, Product Details, Cart, Checkout)
└── tests/
├── api/ REST Assured tests
└── ui/ Selenium tests
src/test/resources/testng.xml Test suite


## Observations
- The API returns **HTTP 200 for every response**, even errors. The real result (400, 404, 405) is only in the `responseCode` field of the body, so tests check the body. A well-designed API would use the matching HTTP status codes.
- An early version of the logout test was flaky because it checked the URL before the redirect finished. It was fixed with an explicit wait rather than a fixed sleep.

## Tools
Java 21, Selenium WebDriver, TestNG, REST Assured, Maven, GitHub Actions

## How to run
1. Install Java 21, Maven and Chrome
2. Clone this repo
3. Run all tests: `mvn test`
4. Run without opening a browser window: `mvn test -Dheadless=true`
5. Open the report: `target/surefire-reports/emailable-report.html`

## Test report
![Test report](test-report.png)