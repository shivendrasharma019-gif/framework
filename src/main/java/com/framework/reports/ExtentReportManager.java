package com.framework.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
/**
 * Creates the ExtentReports HTML report.
 * One shared ExtentReports instance for the whole run; each test gets
 * its own ExtentTest "node" inside it (thread-safe via ThreadLocal).
 */
public class ExtentReportManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static String reportDir;
    private static String runTimestamp; // one timestamp shared by report + screenshots for this run

    public static void initReport() {
        runTimestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        File reportFolder = new File(System.getProperty("user.dir"), "reports");
        reportFolder.mkdirs();
        reportDir = reportFolder.getAbsolutePath();

        File reportFile = new File(reportFolder, "TestExecutionReport_" + runTimestamp + ".html");

        ExtentSparkReporter spark = new ExtentSparkReporter(reportFile.getAbsolutePath());
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("Simple Hybrid Framework Report");
        spark.config().setReportName("OrangeHRM Login - Execution Report");

        extent = new ExtentReports();
        extent.attachReporter(spark);

        System.out.println("[ExtentReportManager] Report will be written to: " + reportFile.getAbsolutePath());
    }

    public static void createTest(String testName) {
        ExtentTest extentTest = extent.createTest(testName);
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static String getReportDir() {
        return reportDir;
    }

    public static String getRunTimestamp() {
        return runTimestamp;
    }

    public static void flushReport() {
        extent.flush();
        System.out.println("[ExtentReportManager] Report flushed to: " + reportDir);
    }
}