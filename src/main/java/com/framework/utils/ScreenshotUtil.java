/**
 * Captures a screenshot and saves it under screenshots/.
 * Used automatically on test failure (see BaseTest.tearDownDriver()).
 *
 * Uses ABSOLUTE paths throughout (based on user.dir, the project root) —
 * both for where the PNG is saved AND for what's passed to
 * addScreenCaptureFromPath() in the report. ExtentReports' relative-path
 * resolution depends on the report file's own folder, which is a common
 * source of "file exists on disk but doesn't show in the report" bugs.
 * An absolute path sidesteps that entirely.
 */
package com.framework.utils;

import com.framework.driver.DriverManager;
import com.framework.reports.ExtentReportManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String capture(String testName) {
        try {
            if (DriverManager.getDriver() == null) {
                System.out.println("Screenshot capture skipped: driver is null (already closed?)");
                return null;
            }

            File src = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            String safeName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");
            String fileTimestamp = new SimpleDateFormat("HHmmss_SSS").format(new Date());
            String fileName = safeName + "_" + fileTimestamp + ".png";

            String runFolderName = ExtentReportManager.getRunTimestamp();
            File runScreenshotFolder = new File(
                    new File(System.getProperty("user.dir"), "screenshots"),
                    runFolderName);
            runScreenshotFolder.mkdirs();

            File dest = new File(runScreenshotFolder, fileName);
            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("[ScreenshotUtil] Screenshot saved: " + dest.getAbsolutePath());

            return dest.getAbsolutePath();

        } catch (Exception e) {
            System.out.println("[ScreenshotUtil] Screenshot capture FAILED: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}