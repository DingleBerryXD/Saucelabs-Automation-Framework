# ============================================================
# Feature: Login - All SauceDemo login scenarios
# ============================================================

@login @regression @smoke
Feature: Login Functionality
  As a user of SauceDemo
  I want to be able to log in with valid credentials
  So that I can access the products

  Background:
    Given the user is on the login page

  # ---- Positive Scenarios ----

  @smoke @positive
  Scenario: Successful login with standard user
    When the user enters username "standard_user"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then the user should be redirected to the inventory page
    And the page title should be "Products"

  @positive
  Scenario Outline: Successful login with valid users
    When the user enters username "<username>"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then the user should be redirected to the inventory page

    Examples:
      | username                  |
      | standard_user             |
      | problem_user              |
      | performance_glitch_user   |
      | error_user                |
      | visual_user               |

  # ---- Negative Scenarios ----

  @negative
  Scenario: Login with locked out user
    When the user enters username "locked_out_user"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then an error message "Epic sadface: Sorry, this user has been locked out." should be displayed

  @negative
  Scenario: Login with invalid username
    When the user enters username "invalid_user"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then an error message "Epic sadface: Username and password do not match any user in this service" should be displayed

  @negative
  Scenario: Login with invalid password
    When the user enters username "standard_user"
    And the user enters password "wrong_password"
    And the user clicks the login button
    Then an error message "Epic sadface: Username and password do not match any user in this service" should be displayed

  @negative
  Scenario: Login with empty username
    When the user enters username ""
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then an error message "Epic sadface: Username is required" should be displayed

  @negative
  Scenario: Login with empty password
    When the user enters username "standard_user"
    And the user enters password ""
    And the user clicks the login button
    Then an error message "Epic sadface: Password is required" should be displayed

  @negative
  Scenario: Login with empty credentials
    When the user enters username ""
    And the user enters password ""
    And the user clicks the login button
    Then an error message "Epic sadface: Username is required" should be displayed

  @negative
  Scenario: Error message closes when X button is clicked
    When the user enters username "invalid_user"
    And the user enters password "invalid_pass"
    And the user clicks the login button
    And the user clicks the error close button
    Then the error message should disappear
    And the login page should still be displayed

  @negative
  Scenario: Fields should be highlighted on error
    When the user enters username "wrong_user"
    And the user enters password "wrong_pass"
    And the user clicks the login button
    Then the username and password fields should be highlighted in red

  # ---- UI Scenarios ----

  @ui
  Scenario: Login page elements are displayed
    Then the login logo should be displayed
    And the login button should be displayed
