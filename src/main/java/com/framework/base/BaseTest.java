package com.framework.base;

import com.aventstack.extentreports.Status;
import com.framework.driver.DriverManager;
import com.framework.reports.ExtentReportManager;
import com.framework.utils.ScreenshotUtil;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

/**
 * Every test class (e.g. LoginDataDrivenTest, LoginKeywordTest) EXTENDS this class.
 *
 * It centralises:
 *  - Starting the ExtentReports report (once, before the whole suite)
 *  - Creating a report entry + opening a browser before each test method
 *  - Logging pass/fail + screenshot-on-failure, THEN closing the browser after each test method
 *  - Flushing (saving) the report after the whole suite finishes
 */
public class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void setupReport() {
        System.out.println("[BaseTest] @BeforeSuite: initializing report");
        ExtentReportManager.initReport();
    }

    @BeforeMethod(alwaysRun = true)
    public void setupDriver(java.lang.reflect.Method method) {
        System.out.println("[BaseTest] @BeforeMethod: starting " + method.getName()
                + " on thread " + Thread.currentThread().getId());
        // Create the report entry FIRST, so getTest() is never null in @AfterMethod
        ExtentReportManager.createTest(method.getName());
        DriverManager.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownDriver(ITestResult result) {
        System.out.println("[BaseTest] @AfterMethod: finishing " + result.getName()
                + " — status: " + statusName(result.getStatus()));
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                String path = ScreenshotUtil.capture(result.getName());
                if (ExtentReportManager.getTest() != null) {
                    ExtentReportManager.getTest().fail("Test Failed: " + result.getThrowable());
                    if (path != null) {
                        ExtentReportManager.getTest().addScreenCaptureFromPath(path);
                    }
                }
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                String path = ScreenshotUtil.capture(result.getName());
                if (ExtentReportManager.getTest() != null) {
                    ExtentReportManager.getTest().log(Status.PASS, "Test Passed");
                    if (path != null) {
                        ExtentReportManager.getTest().addScreenCaptureFromPath(path);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("[BaseTest] Reporting step failed (browser will still close): " + e.getMessage());
            e.printStackTrace();
        } finally {
            DriverManager.quitDriver();
        }
    }
    @AfterSuite(alwaysRun = true)
    public void tearDownReport() {
        System.out.println("[BaseTest] @AfterSuite: flushing report");
        ExtentReportManager.flushReport();
    }

    private String statusName(int status) {
        switch (status) {
            case ITestResult.SUCCESS: return "PASS";
            case ITestResult.FAILURE: return "FAIL";
            case ITestResult.SKIP: return "SKIP";
            default: return "UNKNOWN(" + status + ")";
        }
    }
}

