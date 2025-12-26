package com.yourcompany.test.hooks;

import com.microsoft.playwright.Page;
import com.yourcompany.playwright.driver.DriverManager;

public class PageProvider {
    public Page get() {
        return DriverManager.page();
    }
}
