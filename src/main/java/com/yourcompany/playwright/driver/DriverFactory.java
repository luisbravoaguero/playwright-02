package com.yourcompany.playwright.driver;

import com.microsoft.playwright.*;
import com.yourcompany.config.ConfigManager;
import com.yourcompany.exceptions.FrameworkException;

public final class DriverFactory {
    private DriverFactory() {}

    public static void init() {
        ConfigManager.load();

        Playwright pw = Playwright.create();

        String browserName = ConfigManager.getBrowser();
        BrowserType.LaunchOptions launchOptions = BrowserOptions.launchOptions();

        Browser browser;
        switch (browserName) {
            case "chromium":
            case "chrome":
                browser = pw.chromium().launch(launchOptions);
                break;
            case "firefox":
                browser = pw.firefox().launch(launchOptions);
                break;
            case "webkit":
                browser = pw.webkit().launch(launchOptions);
                break;
            default:
                pw.close();
                throw new FrameworkException("Unsupported browser: " + browserName);
        }

        BrowserContext context = browser.newContext(BrowserOptions.contextOptions());
        Page page = context.newPage();
        page.setDefaultTimeout(ConfigManager.getDefaultTimeoutMs());

        DriverManager.set(pw, browser, context, page);
    }
}
