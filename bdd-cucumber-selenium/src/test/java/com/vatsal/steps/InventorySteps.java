package com.vatsal.steps;

import com.vatsal.pages.InventoryPage;
import com.vatsal.pages.LoginPage;
import io.cucumber.java.en.*;
import org.junit.Assert;

/**
 * InventorySteps: Step definitions for inventory.feature
 */
public class InventorySteps {

    private final LoginPage loginPage = new LoginPage();
    private final InventoryPage inventoryPage = new InventoryPage();

    @Given("I am logged in as {string} with password {string}")
    public void i_am_logged_in_as(String username, String password) {
        loginPage.navigateTo();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Given("I am on the Products dashboard")
    public void i_am_on_the_products_dashboard() {
        Assert.assertTrue("Expected to land on Products dashboard",
                inventoryPage.isOnDashboard());
    }

    @Then("I should see {int} products listed")
    public void i_should_see_n_products(int expectedCount) {
        Assert.assertEquals("Product count mismatch",
                expectedCount, inventoryPage.getProductCount());
    }

    @Then("all product names should be visible")
    public void all_product_names_should_be_visible() {
        Assert.assertTrue("Some product names are not visible or empty",
                inventoryPage.allProductNamesVisible());
    }

    @Then("all product prices should be visible")
    public void all_product_prices_should_be_visible() {
        Assert.assertTrue("Some product prices are not visible or empty",
                inventoryPage.allProductPricesVisible());
    }

    @When("I add the first product to the cart")
    public void i_add_first_product_to_cart() {
        inventoryPage.addFirstProductToCart();
    }

    @When("I remove the first product from the cart")
    public void i_remove_first_product_from_cart() {
        inventoryPage.removeFirstProductFromCart();
    }

    @Then("the cart badge should show {string}")
    public void the_cart_badge_should_show(String expectedCount) {
        Assert.assertEquals("Cart badge count mismatch",
                expectedCount, inventoryPage.getCartBadgeCount());
    }
}
