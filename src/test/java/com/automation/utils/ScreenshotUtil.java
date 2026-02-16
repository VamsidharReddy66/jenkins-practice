package com.automation.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    private static final String SCREENSHOT_DIR = "target/screenshots/";

    public static String captureScreenshot(String screenshotName) {
        try {
            WebDriver driver = DriverManager.getDriver();

            // Create screenshots directory
            File screenshotDir = new File(SCREENSHOT_DIR);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            // Sanitize screenshot name (timestamp already added by caller if needed)
            String sanitizedName = screenshotName
                    .replaceAll("[^a-zA-Z0-9_-]", "_")
                    .replaceAll("_{2,}", "_");

            // Create filename
            String fileName = sanitizedName + ".png";
            String filePath = SCREENSHOT_DIR + fileName;

            // Take and save screenshot
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(screenshot, new File(filePath));

            System.out.println("Screenshot saved: " + filePath);
            return filePath;

        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}