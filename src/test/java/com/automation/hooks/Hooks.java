package com.automation.hooks;

import com.automation.utils.DriverManager;
import com.automation.utils.ScreenshotUtil;
import org.jbehave.core.annotations.AfterScenario;
import org.jbehave.core.annotations.BeforeScenario;
import org.jbehave.core.annotations.AfterScenario.Outcome;

public class Hooks {

    @BeforeScenario
    public void beforeScenario() {
        System.out.println("=== Scenario Started ===");

        // Always initialize driver at start of scenario
        DriverManager.initDriver();
    }

    @AfterScenario(uponOutcome = Outcome.FAILURE)
    public void afterScenarioFailure() {

        System.out.println("=== Scenario Failed - Capturing Screenshot ===");

        try {
            ScreenshotUtil.captureScreenshot("Failed_Scenario");
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
    }

    @AfterScenario
    public void afterScenario() {

        System.out.println("=== Scenario Finished ===");

        DriverManager.quitDriver();
    }
}
