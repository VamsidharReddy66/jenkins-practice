package com.automation.steps;

import com.automation.pages.LoginPage;
import org.jbehave.core.annotations.*;

public class LoginSteps {

    private LoginPage loginPage;

    // ================= LOGIN STEPS =================

    @Given("user launches the application")
    @Alias("user navigates to login page")
    public void launchApplication() {
        loginPage = new LoginPage();
        loginPage.launchApplication();
    }

    @When("user enters username \"$username\" and password \"$password\"")
    public void enterCredentials(String username, String password) {

        if (loginPage == null) {
            throw new IllegalStateException("LoginPage not initialized. Did you forget Given step?");
        }

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("clicks on login button")
    @Alias("user clicks on login button")
    public void clickLoginButton() {

        if (loginPage == null) {
            throw new IllegalStateException("LoginPage not initialized.");
        }

        loginPage.clickLogin();
    }

    @Then("user should see dashboard")
    public void verifyDashboard() {

        if (!loginPage.isLoginSuccessful()) {
            throw new AssertionError("Login was not successful!");
        }
    }

    @Then("user should see login error")
    public void verifyLoginError() {

        String errorMessage = loginPage.getErrorMessage();

        if (errorMessage == null ||
                (!errorMessage.contains("Your username is invalid!") &&
                        !errorMessage.contains("Your password is invalid!"))) {

            throw new AssertionError("Expected login error message not displayed!");
        }
    }

    @Then("user should see error \"$expectedError\"")
    public void verifySpecificError(String expectedError) {

        String actualError = loginPage.getErrorMessage();

        if (actualError == null || !actualError.contains(expectedError)) {

            throw new AssertionError(
                    "Expected: '" + expectedError + "' but got: '" + actualError + "'"
            );
        }
    }

    // ================= ALERT STEPS =================

    @Given("user navigates to alerts page")
    public void navigateToAlertsPage() {
        loginPage = new LoginPage();
        loginPage.openAlertsPage();
    }

    @When("user clicks on JS Alert button")
    public void clickJsAlert() {
        loginPage.clickJsAlert();
    }

    @When("user clicks on JS Confirm button")
    public void clickJsConfirm() {
        loginPage.clickJsConfirm();
    }

    @When("user clicks on JS Prompt button")
    public void clickJsPrompt() {
        loginPage.clickJsPrompt();
    }

    @When("user accepts the alert")
    public void acceptAlert() {
        loginPage.acceptAlert();
    }

    @When("user dismisses the alert")
    public void dismissAlert() {
        loginPage.dismissAlert();
    }

    @When("user enters \"$text\" in alert")
    public void enterTextInAlert(String text) {
        loginPage.enterTextInAlert(text);
    }

    @Then("user should see alert result \"$expectedResult\"")
    public void verifyAlertResult(String expectedResult) {

        String actualResult = loginPage.getAlertResult();

        if (actualResult == null || !actualResult.contains(expectedResult)) {
            throw new AssertionError(
                    "Expected: '" + expectedResult + "' but got: '" + actualResult + "'"
            );
        }
    }
}
