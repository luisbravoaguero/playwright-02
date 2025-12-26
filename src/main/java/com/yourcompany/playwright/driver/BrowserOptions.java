package com.yourcompany.playwright.driver;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.yourcompany.config.ConfigManager;

public final class BrowserOptions {
    private BrowserOptions() {}

    public static BrowserType.LaunchOptions launchOptions() {
        return new BrowserType.LaunchOptions()
                .setHeadless(ConfigManager.isHeadless());
    }

    public static Browser.NewContextOptions contextOptions() {
        // Later you can add: storageState, locale, geolocation, video/trace, etc.
        return new Browser.NewContextOptions();
    }
}
