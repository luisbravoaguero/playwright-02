package com.yourcompany.utils;

import com.microsoft.playwright.Page;
import com.yourcompany.playwright.driver.DriverManager;

public final class WaitUtils {
    private WaitUtils() {}

    public static void waitForLoad() {
        Page page = DriverManager.page();
        page.waitForLoadState();
    }
}
