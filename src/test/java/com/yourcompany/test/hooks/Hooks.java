package com.yourcompany.test.hooks;

import com.yourcompany.playwright.driver.DriverFactory;
import com.yourcompany.playwright.driver.DriverManager;
import io.cucumber.java.*;
import com.yourcompany.reporting.ExtentReportManager;
import com.yourcompany.reporting.ReportLogger;


public class Hooks {

    private final ScenarioContext scenarioContext;

    // PicoContainer injects this automatically
    public Hooks(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        DriverFactory.init();

        // Make Extent test use the real scenario name
        ExtentReportManager.createTest(scenario.getName());
        ReportLogger.info("Scenario started: " + scenario.getName());

        scenarioContext.put("scenarioName", scenario.getName());
    }


    @After
    public void afterScenario(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                String base64 = com.yourcompany.utils.ScreenshotUtils.screenshotBase64();
                scenario.attach(java.util.Base64.getDecoder().decode(base64), "image/png", "failure-screenshot");
                ReportLogger.fail("Scenario failed: " + scenario.getName());
                com.aventstack.extentreports.MediaEntityBuilder media =
                        com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(base64);
                ExtentReportManager.test().fail("Screenshot", media.build());
            } else {
                ReportLogger.pass("Scenario passed: " + scenario.getName());
            }
        } finally {
            DriverManager.cleanup();
        }
    }

}
