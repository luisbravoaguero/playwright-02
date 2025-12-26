package com.yourcompany.playwright.pageobjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.yourcompany.utils.UiSync;

public abstract class BasePage {
    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    // Use these helpers when an action triggers loading/spinners
    protected void clickAndSync(Locator locator) {
        locator.click();
        UiSync.waitForAppIdle(page);
    }

    protected void fillAndSync(Locator locator, String value) {
        locator.fill(value);
        UiSync.waitForAppIdle(page);
    }

    protected void selectAndSync(Locator locator, String value) {
        locator.selectOption(value);
        UiSync.waitForAppIdle(page);
    }

    // Use when you just need a click (no loading expected)
    protected void click(Locator locator) {
        locator.click();
    }

    // Use after navigation or page transition
    public void sync() {
        UiSync.waitForAppIdle(page);
    }
}
