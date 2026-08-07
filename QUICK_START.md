# 🚀 QUICK START GUIDE

## Project Structure Overview

```
SeleniumAutomationFramework/
├── src/main/java/com/keithcontridas/
│   ├── config/          → Type-safe configuration (OWNER pattern)
│   ├── driver/          → Multi-browser factory & browser enum
│   ├── exception/       → Custom exceptions (TimeoutException, FrameworkException)
│   ├── listener/        → TestNG listeners (automatic logging)
│   ├── pages/           → Page Object Models (7 page classes)
│   └── utils/           → Utilities (Logger, WaitUtils, ScreenshotUtils)
├── src/test/java/com/keithcontridas/
│   ├── base/            → BaseTest (setup, teardown, common methods)
│   └── tests/           → Test suites (LoginTests, DropdownTests, AlertsTests)
└── src/main/resources/
    ├── config/          → Configuration files (environment-specific)
    ├── logs/            → Log file outputs
    └── reports/         → Report configuration
```

## Running Tests

### Quick Commands

```bash
# Build the project
mvn clean install

# Run all tests
mvn clean test

# Run smoke tests only
mvn test -Dgroups=smoke

# Run regression tests only  
mvn test -Dgroups=regression

# Run with specific browser
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge

# Run in headless mode
mvn test -Dheadless=true

# Run specific test class
mvn test -Dtest=LoginTests

# Run specific test method
mvn test -Dtest=LoginTests#testSuccessfulLoginWithValidCredentials
```

## Creating New Tests

### Step 1: Create Test Class

```java
package com.keithcontridas.test.tests;

import com.keithcontridas.test.base.BaseTest;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class NewFeatureTests extends BaseTest {
    
    @Test(
        description = "Test description here",
        groups = {"smoke", "regression"}
    )
    public void testNewFeature() {
        // Arrange
        logger.info("TEST: Test description");
        
        // Act
        // Perform test actions using homePage and page objects
        
        // Assert
        // Verify expected results
    }
}
```

### Step 2: Add to testng.xml

```xml
<class name="com.keithcontridas.test.tests.NewFeatureTests"/>
```

## Creating New Page Objects

### Step 1: Create Page Class

```java
package com.keithcontridas.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewPage extends BasePage {
    
    // Locators as constants
    private static final By ELEMENT = By.id("element-id");
    private static final By BUTTON = By.xpath("//button[@type='submit']");
    
    public NewPage(WebDriver driver) {
        super(driver);
    }
    
    // Page methods
    public void performAction() {
        logger.info("Performing action");
        click(ELEMENT);
    }
    
    public String getText() {
        return getText(ELEMENT);
    }
    
    public boolean isPageLoaded() {
        return isElementDisplayed(ELEMENT);
    }
}
```

### Step 2: Reference from HomePage or other pages

```java
public NewPage clickLinkToNewPage() {
    logger.info("Navigating to new page");
    click(NEW_PAGE_LINK);
    return new NewPage(driver);
}
```

## BasePage Methods Reference

### Element Interaction Methods

```java
// Click element
click(By locator);
click(WebElement element);

// Send keys (clear + type)
sendKeys(By locator, String text);
sendKeys(WebElement element, String text);

// Get text
String text = getText(By locator);
String text = getText(WebElement element);

// Get attribute
String value = getAttribute(By locator, String attributeName);

// Check visibility
boolean visible = isElementDisplayed(By locator);

// Check enabled
boolean enabled = isElementEnabled(By locator);

// Check presence (without wait)
boolean present = isElementPresent(By locator);

// Find multiple elements
List<WebElement> elements = findElements(By locator);
```

### Dropdown Methods

```java
// Select by visible text
selectByVisibleText(By locator, String text);

// Select by value attribute
selectByValue(By locator, String value);

// Get selected option text
String selected = getSelectedOptionText(By locator);
```

### Interaction Methods

```java
// Hover over element
hoverOverElement(By locator);

// Scroll element into view
scrollIntoView(WebElement element);

// Scroll page by pixels
scrollPage(int x, int y);

// Switch to frame
switchToFrame(By frameLocator);

// Switch back from frame
switchToMainContent();
```

### Utility Methods

```java
// Execute JavaScript
Object result = executeScript(String script, Object... args);

// Get page title
String title = getPageTitle();

// Get current URL
String url = getCurrentUrl();

// Navigate to URL
navigateTo(String url);

// Refresh page
refreshPage();

// Get all page text
String text = getPageText();

// Check if element contains text
boolean contains = doesElementContainText(By locator, String text);
```

## WaitUtils Methods Reference

```java
// Wait for element to be present in DOM
WebElement element = waitUtils.waitForElementPresence(By locator);

// Wait for element to be visible
WebElement element = waitUtils.waitForElementVisibility(By locator);

// Wait for element to be clickable
WebElement element = waitUtils.waitForElementClickability(By locator);

// Wait for element to be invisible
boolean result = waitUtils.waitForElementInvisibility(By locator);

// Wait for text in element
boolean result = waitUtils.waitForTextInElement(By locator, String text);

// Wait for element to be displayed
boolean result = waitUtils.waitForElementDisplayed(WebElement element);

// Wait for element to be enabled
WebElement element = waitUtils.waitForElementEnabled(By locator);

// Wait for custom condition
T result = waitUtils.waitForCustomCondition(Function<WebDriver, T> condition);

// Wait for element to become stale
boolean result = waitUtils.waitForElementStale(WebElement element);
```

## Configuration Guide

### Environment-Specific Configuration

```properties
# config.properties (default)
browser=chrome
headless=false
environment=qa
explicit.wait=30
base.url=https://the-internet.herokuapp.com/

# config-dev.properties
base.url.dev=https://dev.example.com

# config-qa.properties
base.url.qa=https://qa.example.com

# config-staging.properties
base.url.staging=https://staging.example.com

# config-prod.properties
base.url.production=https://example.com
```

### Accessing Configuration

```java
ConfigManager configManager = ConfigManager.getInstance();
ApplicationConfig config = configManager.getConfig();

// Get values
String browser = config.browser();
int timeout = config.explicitWait();
String baseUrl = configManager.getBaseUrl();  // Environment-aware
```

## Logging Reference

```java
import com.keithcontridas.utils.Logger;

Logger logger = Logger.getInstance();

// Log at different levels
logger.info("Test started");           // General information
logger.debug("Clicking button");       // Detailed debugging
logger.warn("Element not found");      // Potential issues
logger.error("Test failed", exception); // Errors with exception
logger.fatal("Critical failure");      // Severe errors
```

## Common Test Patterns

### Simple Page Navigation

```java
@Test
public void testNavigateBetweenPages() {
    // Arrange
    assertTrue(homePage.isHomePageLoaded());
    
    // Act
    LoginPage loginPage = homePage.clickAuthenticationLink();
    
    // Assert
    assertTrue(loginPage.isLoginPageLoaded());
}
```

### Fluent Test Pattern

```java
@Test
public void testFluentPattern() {
    SecureAreaPage secureAreaPage = homePage
        .clickAuthenticationLink()
        .enterUsername("tomsmith")
        .enterPassword("password")
        .login();
    
    assertTrue(secureAreaPage.isLoginSuccessfulMessageDisplayed());
}
```

### Assertion with Messages

```java
@Test
public void testWithAssertionMessages() {
    String alertText = secureAreaPage.getAlertText();
    assertTrue(
        alertText.contains("You logged in"),
        "Alert should contain success message, but got: " + alertText
    );
}
```

### Constant Test Data

```java
public class LoginTests extends BaseTest {
    private static final String VALID_USERNAME = "tomsmith";
    private static final String VALID_PASSWORD = "SuperSecretPassword!";
    private static final String INVALID_USERNAME = "invalid";
    private static final String INVALID_PASSWORD = "wrong";
    
    @Test
    public void testWithConstants() {
        LoginPage loginPage = homePage.clickAuthenticationLink();
        SecureAreaPage secureAreaPage = loginPage.loginWithCredentials(
            VALID_USERNAME,
            VALID_PASSWORD
        );
    }
}
```

## Test Organization (Groups)

```java
@Test(groups = {"smoke"})           // Quick sanity checks
public void testCriticalFeature() {}

@Test(groups = {"regression"})      // Full feature validation
public void testCompleteWorkflow() {}

@Test(groups = {"smoke", "regression"})  // Both
public void testImportantFeature() {}
```

## Troubleshooting

### NoSuchElementException

```java
// Problem
WebElement element = driver.findElement(locator);  // No wait

// Solution
WebElement element = waitUtils.waitForElementVisibility(locator);
```

### StaleElementReferenceException

```java
// Problem
WebElement element = driver.findElement(locator);
Thread.sleep(2000);  // DOM changes
element.click();  // Stale!

// Solution
waitUtils.waitForElementClickability(locator);  // Re-finds element
```

### Test Flakiness

```java
// Problem
driver.findElement(locator).click();
String text = driver.findElement(locator).getText();  // Element not ready

// Solution
click(locator);  // Uses waitForElementClickability
String text = getText(locator);  // Uses waitForElementVisibility
```

### Configuration Not Loading

```
Ensure files exist:
✓ src/main/resources/config/config.properties
✓ src/main/resources/config/config-${environment}.properties

Check file paths and property names are correct
Verify Maven processes resources: mvn clean process-resources
```

## Performance Tips

1. **Use static final locators** - No regex compilation on each use
2. **Proper waits** - Faster than implicit/hard sleeps
3. **Headless mode** - 20-30% faster execution
4. **Parallel tests** - Use thread-safe base class
5. **Screenshot on failure only** - I/O intensive operation
6. **Minimize logging** - Log at INFO level, not DEBUG in CI

## CI/CD Integration

### Jenkins Example

```groovy
pipeline {
    agent any
    stages {
        stage('Build') {
            steps {
                sh 'mvn clean install -DskipTests'
            }
        }
        stage('Smoke Tests') {
            steps {
                sh 'mvn test -Dgroups=smoke'
            }
        }
        stage('Regression Tests') {
            steps {
                sh 'mvn test -Dgroups=regression'
            }
        }
    }
    post {
        always {
            publishHTML target: [
                reportDir: 'reports',
                reportFiles: 'SparkReport.html',
                reportName: 'Test Report'
            ]
        }
    }
}
```

## Best Practices Checklist

- [ ] Use explicit waits, not Thread.sleep()
- [ ] Page validation methods (isPageLoaded)
- [ ] Meaningful assertion messages
- [ ] Test independence (no shared state)
- [ ] Arrange-Act-Assert pattern
- [ ] Descriptive test names
- [ ] Test grouping (smoke, regression)
- [ ] No hardcoded values (use constants)
- [ ] Proper exception handling
- [ ] Logging at appropriate levels
- [ ] Screenshots on failure
- [ ] No database/API side effects
- [ ] Clean test data

---

**For complete documentation, see: README.md and REFACTORING_SUMMARY.md**

