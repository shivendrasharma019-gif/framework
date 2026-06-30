package com.framework.pages;

import com.framework.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for the OrangeHRM Dashboard page (shown after successful login).
 */
public class DashboardPage extends BasePage {

    @FindBy(css = ".oxd-topbar-header-breadcrumb-module")
    private WebElement dashboardHeader;

    public boolean isDashboardDisplayed() {
        return isDisplayed(dashboardHeader);
    }

    public String getHeaderText() {
        return getText(dashboardHeader);
    }
}
