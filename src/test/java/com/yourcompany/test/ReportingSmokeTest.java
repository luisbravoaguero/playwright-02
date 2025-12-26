package com.yourcompany.test;

import com.yourcompany.playwright.driver.DriverFactory;
import com.yourcompany.playwright.driver.DriverManager;
import com.yourcompany.reporting.ReportLogger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ReportingSmokeTest {

    @BeforeMethod
    public void setup() {
        DriverFactory.init();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.cleanup();
    }

    @Test
    public void shouldAttachScreenshotOnFailure() {
        DriverManager.page().navigate("https://example.com");
        ReportLogger.info("Navigated to example.com");

        // Intentionally fail to confirm screenshot is attached in Extent report
        Assert.assertEquals(DriverManager.page().title(), "NOT_THE_TITLE");
    }
}
