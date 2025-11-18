# Playwright Java Automation Framework  
A lightweight UI + API test automation framework built with **Java**, **Playwright**, **Cucumber (Gherkin)**, and **JUnit 5**.  
Designed for clean, readable BDD scenarios and easy CI/CD integration.

---

## 🚀 Features
### ✅ UI Testing (Playwright)
- Fast, reliable browser automation using Playwright for Java  
- Reusable page actions and selectors  
- Parameterised login steps  
- Positive & negative authentication flows  
- Automatic waits and resilient element handling  

### ✅ API Testing
- Uses Java HTTP Client  
- Clean JSON parsing via Jackson `JsonNode`  
- Structured assertions (no string-based assertions)  
- Authentication scenarios with valid & invalid data  

### ✅ BDD Support
- Gherkin feature files (`.feature`)  
- Step definitions mapped cleanly to UI and API tests  
- Full Cucumber JUnit 5 integration  

### ✅ Reporting
- Standard Maven Surefire reports  
- HTML reports generated at:  


## Project Structure

```bash
src/
 ├─ test/
 │   ├─ resources/
 │   │   └─ features/
 │   │        └─ example.feature
 │   └─ java/
 │       ├─ steps/
 │       ├─ api/
 │       └─ support/
playwright.config
pom.xml
README.md
```

## Prerequisites

Make sure you have:

Java 17+
Maven 3.8+

Node is NOT required (Playwright Java manages browsers itself)

## Installation

Clone Repo: 

```bash
git clone https://github.com/your-org/playwright-java-framework.git
cd playwright-java-framework
```

Install project dependencies:

```bash
mvn clean install
```

Install Playwright browsers:

```bash
mvn exec:java \
  -Dexec.mainClass="com.microsoft.playwright.CLI" \
  -Dexec.args="install --with-deps"
```

## Environment Variables

The framework uses environment variables for authentication + API testing.

Set them before running tests:

macOS / Linux

```bash
export DOMTREE_USER="your-email"
export DOMTREE_PASS="your-password"
export DOMTREE_API_BASE="https://api.domtree.com"
```

Windows (Powershell)

```bash
setx DOMTREE_USER "your-email"
setx DOMTREE_PASS "your-password"
setx DOMTREE_API_BASE "https://api.domtree.com"
```

## Running Tests

Run the full test suite:

```bash
mvn test
```

Run a specific feature file:

```bash
mvn test -Dcucumber.features="src/test/resources/features/login.feature"
```

Run a tagged subset:

```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

## Reports

Reports are generated automatically under:

```bash
target/cucumber-reports/
```

Includes:

cucumber-report.html
JUnit XML results (useful for CI/CD dashboards)

## Writing Tests

Add a new .feature file under:

```bash
src/test/resources/features/
```

## Example UI Feature (login.feature)

```bash
Feature: Login

  @ui
  Scenario: Successful login
    Given I open the Domtree login page
    When I log in with username "domtree-test" and password "domtree-password"
    Then I should see the login success message

  @ui
  Scenario: Login attempt with valid username and invalid password
    Given I open the Domtree login page
    When I log in with username "domtree-test" and password "wrong-password"
    Then I should see an invalid login error message
```

## Example API Feature (api_login.feature)

```bash
Feature: Login API

  @api
  Scenario: Login attempt with correct username and incorrect password
    Given I have a valid username and an invalid password
    When I send the login API request
    Then the API should return invalid credential response
```

Implement step definitions in:

```bash
src/test/java/steps/
```

## API Step (JSON Parsing with Jackson)

```bash
ObjectMapper mapper = new ObjectMapper();
JsonNode json = mapper.readTree(response.body());

assertFalse(json.get("success").asBoolean());
assertEquals(401, json.get("status").asInt());
assertEquals("Invalid username or password", json.get("message").asText());
assertEquals("INVALID_CREDENTIALS", json.get("error").asText());
```

## CI/CD Integration

A ready GitHub Actions workflow is included:

```bash
.github/workflows/ci.yml
```

It:

Sets up Java
Installs Playwright browsers
Runs tests
Publishes reports

To use secrets in CI:

```bash
DOMTREE_USER
DOMTREE_PASS
DOMTREE_API_BASE
```

Add them in GitHub → Settings → Secrets → Actions.
