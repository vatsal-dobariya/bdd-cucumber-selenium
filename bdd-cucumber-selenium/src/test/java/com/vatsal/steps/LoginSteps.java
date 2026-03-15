package com.vatsal.steps;

import com.vatsal.pages.InventoryPage;
import com.vatsal.pages.LoginPage;
import io.cucumber.java.en.*;
import org.junit.Assert;

/**
 * LoginSteps: Step definitions for login.feature
 */
public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();
    private final InventoryPage inventoryPage = new InventoryPage();

    @Given("I am on the Sauce Demo login page")
    public void i_am_on_the_login_page() {
        loginPage.navigateTo();
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("I click the login button")
    public void i_click_login_button() {
        loginPage.clickLogin();
    }

    @Then("I should be redirected to the Products dashboard")
    public void i_should_be_on_dashboard() {
        Assert.assertTrue("Expected to be on Products dashboard",
                inventoryPage.isOnDashboard());
    }

    @Then("the page title should be {string}")
    public void the_page_title_should_be(String expectedTitle) {
        Assert.assertEquals("Page title mismatch",
                expectedTitle, inventoryPage.getPageTitle());
    }

    @Then("I should see an error message containing {string}")
    public void i_should_see_error_message(String expectedText) {
        Assert.assertTrue("Expected error to be displayed", loginPage.isErrorDisplayed());
        Assert.assertTrue("Error message did not contain: " + expectedText,
                loginPage.getErrorMessage().contains(expectedText));
    }

    @When("I open the navigation menu")
    public void i_open_navigation_menu() {
        inventoryPage.openMenu();
    }

    @When("I click logout")
    public void i_click_logout() {
        inventoryPage.logout();
    }

    @Then("I should be back on the login page")
    public void i_should_be_on_login_page() {
        Assert.assertEquals("Expected to return to login page",
                "Swag Labs", loginPage.getPageTitle());
    }
}
