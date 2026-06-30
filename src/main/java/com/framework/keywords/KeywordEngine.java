package com.framework.keywords;

import com.framework.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * KEYWORD-DRIVEN LAYER
 * Reads ONE TestStep (e.g. keyword="type", locatorValue="username", value="Admin")
 * and performs the matching Selenium action.
 *
 * This is what allows keywords.json (plain JSON, no Java) to actually
 * drive the browser.
 */
public class KeywordEngine {

    private WebDriver driver;
    private WebDriverWait wait;

    public KeywordEngine() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void execute(TestStep step) {
        String keyword = step.getKeyword();

        switch (keyword) {
            case "open":
                driver.get(step.getValue());
                break;

            case "type":
                WebElement typeEl = findElement(step);
                wait.until(ExpectedConditions.visibilityOf(typeEl));
                typeEl.clear();
                typeEl.sendKeys(step.getValue());
                break;

            case "click":
                WebElement clickEl = findElement(step);
                wait.until(ExpectedConditions.elementToBeClickable(clickEl)).click();
                break;

            case "verify_text":
                WebElement verifyEl = findElement(step);
                String actual = verifyEl.getText();
                if (!actual.contains(step.getValue())) {
                    throw new AssertionError("Expected text '" + step.getValue()
                            + "' but found '" + actual + "'");
                }
                break;

            case "verify_title":
                String actualTitle = driver.getTitle();
                if (!actualTitle.contains(step.getValue())) {
                    throw new AssertionError("Expected title to contain '" + step.getValue()
                            + "' but was '" + actualTitle + "'");
                }
                break;

            default:
                throw new RuntimeException("Unknown keyword: " + keyword);
        }
    }

    private WebElement findElement(TestStep step) {
        By locator = buildLocator(step.getLocatorType(), step.getLocatorValue());
        return driver.findElement(locator);
    }

    private By buildLocator(String type, String value) {
        switch (type.toLowerCase()) {
            case "id": return By.id(value);
            case "name": return By.name(value);
            case "xpath": return By.xpath(value);
            case "css": return By.cssSelector(value);
            default: throw new RuntimeException("Unsupported locator type: " + type);
        }
    }
}
