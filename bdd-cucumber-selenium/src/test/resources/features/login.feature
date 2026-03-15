@Login
Feature: User Authentication - Sauce Demo
  As a user of the Sauce Demo application
  I want to be able to login and logout
  So that I can access and securely exit the application

  Background:
    Given I am on the Sauce Demo login page

  @Smoke @ValidLogin
  Scenario: Successful login with valid credentials
    When I enter username "standard_user" and password "secret_sauce"
    And I click the login button
    Then I should be redirected to the Products dashboard
    And the page title should be "Products"

  @Smoke @InvalidLogin
  Scenario: Login fails with invalid password
    When I enter username "standard_user" and password "wrong_password"
    And I click the login button
    Then I should see an error message containing "Username and password do not match"

  @Regression
  Scenario: Login fails with empty username
    When I enter username "" and password "secret_sauce"
    And I click the login button
    Then I should see an error message containing "Username is required"

  @Regression
  Scenario: Login fails with empty password
    When I enter username "standard_user" and password ""
    And I click the login button
    Then I should see an error message containing "Password is required"

  @Regression
  Scenario: Locked out user cannot login
    When I enter username "locked_out_user" and password "secret_sauce"
    And I click the login button
    Then I should see an error message containing "locked out"

  @Smoke @Logout
  Scenario: User can logout after successful login
    When I enter username "standard_user" and password "secret_sauce"
    And I click the login button
    Then I should be redirected to the Products dashboard
    When I open the navigation menu
    And I click logout
    Then I should be back on the login page
