Feature: Login

  @Login
  Scenario: Successful login on SauceDemo
    Given I open the application
    When I login with username "standard_user" and password "secret_sauce"
    Then I should see the products page
    Then I add a product to the cart
