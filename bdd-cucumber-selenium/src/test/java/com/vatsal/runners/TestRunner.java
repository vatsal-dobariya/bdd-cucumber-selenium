package com.vatsal.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * TestRunner: Entry point for Cucumber test execution.
 * Tags can be overridden at runtime: -Dcucumber.filter.tags="@Smoke"
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.vatsal.steps", "com.vatsal.hooks"},
        tags = "not @Ignore",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "junit:target/cucumber-reports/cucumber.xml"
        },
        monochrome = true,
        publish = false
)
public class TestRunner {
    // Entry point — no code needed here
}
