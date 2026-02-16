package com.automation.utils;

import com.automation.enums.BrowserType;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class DriverManager {

    private static WebDriver driver;

    public static void initDriver() {

        if (driver != null) {
            return;
        }

        String browserName = System.getProperty("browser", "CHROME");
        BrowserType browser = BrowserType.valueOf(browserName.toUpperCase());

        switch (browser) {

            case CHROME:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(getChromeOptions(false));
                break;

            case CHROME_HEADLESS:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(getChromeOptions(true));
                break;

            case FIREFOX:
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            case EDGE:
                setupEdgeDriver();
                driver = new EdgeDriver(getEdgeOptions());
                break;

            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        driver.manage().window().maximize();
        System.out.println("========== " + browser + " DRIVER INITIALIZED ==========");
    }

    private static void setupEdgeDriver() {

        String localDriverPath = "C:\\webdrivers\\msedgedriver.exe";
        File localDriver = new File(localDriverPath);

        if (localDriver.exists()) {
            System.setProperty("webdriver.edge.driver", localDriverPath);
        } else {
            WebDriverManager.edgedriver().setup();
        }
    }

    private static ChromeOptions getChromeOptions(boolean headless) {

        ChromeOptions options = new ChromeOptions();

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
        }

        options.addArguments("--incognito");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        return options;
    }

    private static EdgeOptions getEdgeOptions() {

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--inprivate");
        options.addArguments("--disable-notifications");

        return options;
    }

    // 🔥 IMPORTANT FIX HERE
    public static WebDriver getDriver() {
        return driver;   // ❌ NO exception throwing
    }

    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("========== DRIVER CLOSED ==========");
        }
    }
}
