package com.yourcompany.test.stepdefinitions;

import com.yourcompany.config.EnvironmentConfig;
import com.yourcompany.playwright.driver.DriverManager;
import com.yourcompany.playwright.pageobjects.LoginPage;
import com.yourcompany.playwright.pageobjects.ProductsPage;
import com.yourcompany.test.hooks.PageProvider;
import io.cucumber.java.en.*;

public class LoginSteps {

    private final LoginPage loginPage;
    private final ProductsPage productsPage;

    public LoginSteps(PageProvider pageProvider) {
        this.loginPage = new LoginPage(pageProvider.get());
        this.productsPage = new ProductsPage(pageProvider.get());
    }

    @Given("I open the application")
    public void iOpenTheApplication() {
        DriverManager.page().navigate(EnvironmentConfig.getAppUrl());
    }

    @When("I login with username {string} and password {string}")
    public void iLoginWithUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("I should see the products page")
    public void iShouldSeeTheProductsPage() {
        productsPage.assertLoaded();
    }

    @Then("I add a product to the cart")
    public void iAddAProductToTheCart() {
        productsPage.addProductsToCart();
    }
}
