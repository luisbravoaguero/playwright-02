package com.yourcompany.test;

import com.microsoft.playwright.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

public class BootTest {
    private static final Logger log = LoggerFactory.getLogger(BootTest.class);

    @Test
    public void shouldLaunchBrowserAndClose() {
        log.info("LEVEL1_OK: Starting Playwright BootTest");

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(true)
            );
            Page page = browser.newPage();
            page.navigate("https://example.com");
            log.info("Title is: {}", page.title());
            browser.close();
        }

        log.info("LEVEL1_OK: Finished Playwright BootTest");
    }
}
