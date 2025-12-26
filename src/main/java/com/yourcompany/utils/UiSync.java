package com.yourcompany.utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.yourcompany.config.ConfigManager;
import com.yourcompany.exceptions.FrameworkException;
import com.yourcompany.playwright.driver.DriverManager;

public final class UiSync {

    private UiSync() {}

    /** Default entry point for your framework (uses DriverManager.page + properties). */
    public static void waitForAppIdle() {
        Page page = DriverManager.page();
        waitForAppIdle(page);
    }

    /** Uses configured spinner XPath + quiet period to handle multiple waves. */
    public static void waitForAppIdle(Page page) {
        ConfigManager.load();

        String spinnerXpath = ConfigManager.getGlobal("ui.spinner.xpath");
        if (spinnerXpath == null || spinnerXpath.isBlank()) {
            // If you haven't configured it yet, fail early with a clear message
            throw new FrameworkException("Missing global.properties key: ui.spinner.xpath");
        }

        int quietMs = parseIntOrDefault(ConfigManager.getGlobal("ui.spinner.quietMs"), 250);
        int timeoutMs = parseIntOrDefault(ConfigManager.getGlobal("ui.spinner.timeoutMs"), 30000);

        Locator spinner = page.locator("xpath=" + spinnerXpath);
        waitForSpinnerWavesToFinish(spinner, quietMs, timeoutMs);
    }

    /**
     * Waits until spinner is hidden AND stays hidden for quietMs.
     * This handles "wave 1 -> wave 2 -> wave 3" using the SAME locator.
     */
    public static void waitForSpinnerWavesToFinish(Locator spinner, int quietMs, int timeoutMs) {
        long deadline = System.currentTimeMillis() + timeoutMs;

        while (true) {
            long remaining = deadline - System.currentTimeMillis();
            if (remaining <= 0) {
                throw new FrameworkException("Timed out waiting for spinner waves to finish after " + timeoutMs + "ms");
            }

            // Wait for spinner to become hidden (or detached). This is the key.
            spinner.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.HIDDEN)
                    .setTimeout((double) remaining));

            // Quiet period: give time for "wave 2" to appear after wave 1 disappears.
            // (We intentionally use Playwright's wait, not Thread.sleep)
            spinner.page().waitForTimeout(quietMs);

            // If it reappeared, loop again.
            if (spinner.isVisible()) {
                continue;
            }

            // Stayed hidden during quiet period -> app is "idle"
            return;
        }
    }

    private static int parseIntOrDefault(String value, int defaultVal) {
        try {
            if (value == null || value.isBlank()) return defaultVal;
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return defaultVal;
        }
    }
}
