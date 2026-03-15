package com.vatsal.hooks;

import com.vatsal.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Hooks: Cucumber Before/After hooks for setup, teardown, and screenshot capture.
 */
public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("▶ Starting scenario: " + scenario.getName());
        DriverManager.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            // Capture screenshot on failure and attach to Cucumber report
            try {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Screenshot on Failure");
                System.out.println("📸 Screenshot captured for failed scenario: " + scenario.getName());
            } catch (Exception e) {
                System.out.println("Could not capture screenshot: " + e.getMessage());
            }
        }
        System.out.println("⏹ Finished scenario: " + scenario.getName() +
                " | Status: " + scenario.getStatus());
        DriverManager.quitDriver();
    }
}
