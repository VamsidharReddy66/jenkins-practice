package com.automation.pages;

import com.automation.utils.DriverManager;
import com.automation.utils.WaitHelper;
import com.automation.utils.ElementHelper;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    private WebDriver driver;
    private WaitHelper waitHelper;
    private ElementHelper elementHelper;

    // ================= URLS =================
    private final String loginUrl = "https://the-internet.herokuapp.com/login";
    private final String alertsUrl = "https://the-internet.herokuapp.com/javascript_alerts";

    // ================= LOGIN LOCATORS =================
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By flashMessage = By.id("flash");
    private By logoutButton = By.cssSelector(".icon-2x.icon-signout");

    // ================= ALERT LOCATORS =================
    private By jsAlertButton = By.xpath("//button[text()='Click for JS Alert']");
    private By jsConfirmButton = By.xpath("//button[text()='Click for JS Confirm']");
    private By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
    private By alertResultText = By.id("result");

    public LoginPage() {
        this.driver = DriverManager.getDriver();
        this.waitHelper = new WaitHelper(driver);
        this.elementHelper = new ElementHelper(driver);
    }

    // ================= LOGIN METHODS =================

    public void launchApplication() {
        driver.get(loginUrl);
        waitHelper.waitForElementToBeVisible(usernameField);
    }

    public void enterUsername(String username) {
        WebElement user = waitHelper.waitForElementToBeVisible(usernameField);
        user.clear();
        user.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement pass = waitHelper.waitForElementToBeVisible(passwordField);
        pass.clear();
        pass.sendKeys(password);
    }

    public void clickLogin() {
        WebElement button = waitHelper.waitForElementToBeClickable(loginButton);
        button.click();
    }

    public boolean isLoginSuccessful() {
        try {
            waitHelper.waitForElementToBeVisible(logoutButton);
            return driver.findElement(flashMessage)
                    .getText()
                    .contains("You logged into a secure area!");
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            WebElement message = waitHelper.waitForElementToBeVisible(flashMessage);
            return message.getText();
        } catch (Exception e) {
            return null;
        }
    }

    // ================= ALERT METHODS =================

    public void openAlertsPage() {
        driver.get(alertsUrl);
        waitHelper.waitForElementToBeVisible(jsAlertButton);
    }

    public void clickJsAlert() {
        waitHelper.waitForElementToBeClickable(jsAlertButton).click();
    }

    public void clickJsConfirm() {
        waitHelper.waitForElementToBeClickable(jsConfirmButton).click();
    }

    public void clickJsPrompt() {
        waitHelper.waitForElementToBeClickable(jsPromptButton).click();
    }

    public void acceptAlert() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public void dismissAlert() {
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }

    public void enterTextInAlert(String text) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
    }

    public String getAlertResult() {
        return waitHelper
                .waitForElementToBeVisible(alertResultText)
                .getText();
    }
}
