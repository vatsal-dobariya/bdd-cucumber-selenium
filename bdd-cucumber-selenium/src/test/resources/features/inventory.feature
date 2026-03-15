@Inventory
Feature: Product Inventory - Sauce Demo
  As a logged-in user
  I want to browse and interact with the product inventory
  So that I can add items to my cart and proceed to checkout

  Background:
    Given I am logged in as "standard_user" with password "secret_sauce"
    And I am on the Products dashboard

  @Smoke
  Scenario: Products page displays correct number of items
    Then I should see 6 products listed

  @Regression
  Scenario: Product names are visible and not empty
    Then all product names should be visible

  @Regression
  Scenario: Product prices are displayed
    Then all product prices should be visible

  @Smoke
  Scenario: User can add a product to cart
    When I add the first product to the cart
    Then the cart badge should show "1"

  @Regression
  Scenario: User can remove a product from cart
    When I add the first product to the cart
    Then the cart badge should show "1"
    When I remove the first product from the cart
    Then the cart badge should show "0"
