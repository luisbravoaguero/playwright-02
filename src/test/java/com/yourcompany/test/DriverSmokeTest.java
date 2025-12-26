package com.yourcompany.test;

import com.yourcompany.playwright.driver.DriverFactory;
import com.yourcompany.playwright.driver.DriverManager;
import com.yourcompany.utils.WaitUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

public class DriverSmokeTest {
    private static final Logger log = LoggerFactory.getLogger(DriverSmokeTest.class);

    @Test
    public void shouldStartDriverNavigateAndCleanup() {
        log.info("LEVEL3_OK: init driver");
        DriverFactory.init();

        DriverManager.page().navigate("https://example.com");
        WaitUtils.waitForLoad();
        log.info("LEVEL3_OK: title={}", DriverManager.page().title());

        DriverManager.cleanup();
        log.info("LEVEL3_OK: cleanup done");
    }
}
