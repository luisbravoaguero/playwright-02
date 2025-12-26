package com.yourcompany.playwright.pageobjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.yourcompany.asserts.ElementAsserts;

public class ProductsPage extends BasePage {

    private final Locator title;
    private final Locator buttonAddToCart;
    private final Locator buttonRemoveToCart;

    public ProductsPage(Page page) {
        super(page);
        this.title = page.locator(".title");
        this.buttonAddToCart = page.locator("//button[@id='add-to-cart-sauce-labs-backpack']");
        this.buttonRemoveToCart = page.locator("//button[@id='remove-sauce-labs-backpack']");
    }

    public void assertLoaded() {
        ElementAsserts.assertVisible(title, "Products title should be visible after login");
        String text = title.textContent();
        if (text == null || !text.trim().equalsIgnoreCase("Products")) {
            throw new AssertionError("Expected page title 'Products' but was: " + text);
        }
    }

    public void addProductsToCart(){
        buttonAddToCart.click();
        ElementAsserts.assertVisible(buttonRemoveToCart, "button 'Remove' visible in the product 'Sauce Labs Backpack added to cart'");
    }
}
