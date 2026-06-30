package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.driver.DriverManager;
import com.framework.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class AdminDeleteUserTest extends BaseTest {

    private static final By USERNAME_LABEL = By.tagName("p");
    private static final By PASSWORD_LABEL = By.xpath("//p[2]");
    private static final By USERNAME_INPUT = By.name("username");
    private static final By PASSWORD_INPUT = By.name("password");
    private static final By LOGIN_BUTTON = By.xpath("//button[@type='submit']");
    private static final By DASHBOARD_HEADER = By.cssSelector(".oxd-topbar-header-breadcrumb-module");
    private static final By ADMIN_MENU = By.xpath("//span[text()='Admin']");
    private static final By SYSTEM_USERS_HEADER = By.xpath("//h5[text()='System Users']");
    private static final By USER_NAME_TO_DELETE = By.xpath("(//div[@class=\"oxd-table-cell oxd-padding-cell\"][2])[2]");
    private static final By TRASH_ICON = By.xpath("(//i[contains(@class,'bi-trash')])[2]");
    private static final By CONFIRM_DELETE_BUTTON = By.xpath("//button[normalize-space()='Yes, Delete']");
    private static final By NO_RECORDS = By.xpath("//div[text()='No Records Found']");
    private static final By USERNAME_SEARCH_INPUT = By.xpath("//label[text()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input");
    private static final By SEARCH_BUTTON = By.xpath("//button[@type='submit']");
    private static final By SUCCESS_MESSAGE = By.xpath("//*[contains(@class,'content--success')]");
    
    @Test(groups = "smoke")
    public void testDeleteSecondUserFromAdminUserList() {

        WebDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Step 1: Open the OrangeHRM page
        driver.get(ConfigReader.get("base.url"));

        // Step 2: Fetch username/password from the on-page label (NOT hardcoded)
        String username = wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME_LABEL)).getText().split(":")[1].trim();;
        String password = driver.findElement(PASSWORD_LABEL).getText().split(":")[1].trim();
        
        // Step 3: Send username and password 
        driver.findElement(USERNAME_INPUT).sendKeys(username);
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
        
        // Step 4: Click Login Button
        driver.findElement(LOGIN_BUTTON).click();

        //Step 5: wait for dashboard header to wait
        wait.until(ExpectedConditions.visibilityOfElementLocated(DASHBOARD_HEADER));

        // Step 6: Navigate to Admin page
        wait.until(ExpectedConditions.elementToBeClickable(ADMIN_MENU)).click();
        
        // Step 7: wait for system users header to wait
        wait.until(ExpectedConditions.visibilityOfElementLocated(SYSTEM_USERS_HEADER));

        // Step 8: Store the username of the 2nd record before deleting it
        String userNameToBeDelte = wait.until(ExpectedConditions.visibilityOfElementLocated(USER_NAME_TO_DELETE)).getText();
        
        // Step 9: Click the delete (trash) icon for second row
        driver.findElement(TRASH_ICON).click();

        // Step 10: Click on Confirm delete button
        wait.until(ExpectedConditions.elementToBeClickable(CONFIRM_DELETE_BUTTON)).click();
        
        // Step 11: check Success message of delete
        Assert.assertTrue(driver.findElement(SUCCESS_MESSAGE).getText().contains("Success"));
        Assert.assertTrue(driver.findElement(SUCCESS_MESSAGE).getText().contains("Successfully Deleted"));
        
        // Step 12: Check that user is not exist 
        List<WebElement> users = driver.findElements(USER_NAME_TO_DELETE);
        Assert.assertTrue(
            users.isEmpty() || !users.get(0).getText().contains(userNameToBeDelte),
            "Deleted user '" + userNameToBeDelte + "' still exists.");
    }
}