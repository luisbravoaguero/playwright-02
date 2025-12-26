package com.yourcompany.playwright.pageobjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage extends BasePage {

    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginButton;

    public LoginPage(Page page) {
        super(page);
        this.usernameInput = page.locator("#user-name");
        this.passwordInput = page.locator("#password");
        this.loginButton   = page.locator("#login-button");
    }

    public void login(String username, String password) {
        // These usually don't trigger spinner waves by themselves
        usernameInput.fill(username);
        passwordInput.fill(password);

        // This typically triggers navigation + spinners -> MUST sync
        clickAndSync(loginButton);
    }
}
