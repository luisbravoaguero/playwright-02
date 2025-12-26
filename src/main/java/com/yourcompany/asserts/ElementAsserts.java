package com.yourcompany.asserts;

import com.microsoft.playwright.Locator;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class ElementAsserts {
    private ElementAsserts() {}

    public static void assertVisible(Locator locator, String message) {
        try {
            assertThat(locator).isVisible();
        } catch (AssertionError e) {
            throw new AssertionError(message, e);
        }
    }

    public static void assertHidden(Locator locator, String message) {
        try {
            assertThat(locator).isHidden();
        } catch (AssertionError e) {
            throw new AssertionError(message, e);
        }
    }

    public static void assertEnabled(Locator locator, String message) {
        try {
            assertThat(locator).isEnabled();
        } catch (AssertionError e) {
            throw new AssertionError(message, e);
        }
    }

    public static void assertTextContains(Locator locator, String expectedPart, String message) {
        String text = locator.textContent();
        if (text == null || !text.contains(expectedPart)) {
            throw new AssertionError(message + " | Actual: " + text);
        }
    }
}
