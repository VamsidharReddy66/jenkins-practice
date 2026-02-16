package com.automation.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ElementHelper {

    private WebDriver driver;
    private Actions actions;
    private JavascriptExecutor js;

    public ElementHelper(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
    }

    // ========== Actions Class Methods ==========

    public void hoverOverElement(WebElement element) {
        actions.moveToElement(element).perform();
    }

    public void doubleClick(WebElement element) {
        actions.doubleClick(element).perform();
    }

    public void rightClick(WebElement element) {
        actions.contextClick(element).perform();
    }

    public void dragAndDrop(WebElement source, WebElement target) {
        actions.dragAndDrop(source, target).perform();
    }

    public void pressEnter() {
        actions.sendKeys(Keys.ENTER).perform();
    }

    public void sendKeysWithActions(WebElement element, String text) {
        actions.moveToElement(element).click().sendKeys(text).perform();
    }

    // ========== JavaScript Executor Methods ==========

    public void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void clickByJS(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }

    public void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    public void scrollToTop() {
        js.executeScript("window.scrollTo(0, 0)");
    }

    public void highlightElement(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid red'", element);
    }

    public String getPageTitle() {
        return (String) js.executeScript("return document.title;");
    }

    public void refreshPageByJS() {
        js.executeScript("history.go(0)");
    }

    // ========== Dropdown Methods ==========

    public void selectByVisibleText(WebElement dropdown, String text) {
        new Select(dropdown).selectByVisibleText(text);
    }

    public void selectByValue(WebElement dropdown, String value) {
        new Select(dropdown).selectByValue(value);
    }

    public void selectByIndex(WebElement dropdown, int index) {
        new Select(dropdown).selectByIndex(index);
    }

    public String getSelectedOption(WebElement dropdown) {
        return new Select(dropdown).getFirstSelectedOption().getText();
    }

    public int getDropdownOptionsCount(WebElement dropdown) {
        return new Select(dropdown).getOptions().size();
    }

    // ========== File Upload ==========

    public void uploadFile(WebElement fileInput, String filePath) {
        fileInput.sendKeys(filePath);
    }
}