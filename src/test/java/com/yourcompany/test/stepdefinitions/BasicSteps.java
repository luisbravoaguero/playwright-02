package com.yourcompany.test.stepdefinitions;

import com.yourcompany.playwright.driver.DriverManager;
import com.yourcompany.utils.WaitUtils;
import io.cucumber.java.en.Given;
import org.testng.Assert;

public class BasicSteps {

    @Given("I open example page")
    public void iOpenExamplePage() {
        DriverManager.page().navigate("https://example.com");
        WaitUtils.waitForLoad();
        Assert.assertTrue(DriverManager.page().title().toLowerCase().contains("example"));
    }
}
