# ============================================================
# Feature: End-to-End User Journeys
# ============================================================

@e2e @regression
Feature: End-to-End User Journeys
  Complete user workflows from login to order completion

  @smoke @e2e
  Scenario: Full happy path - login, add product, checkout, confirm
    Given the user is on the login page
    When the user enters username "standard_user"
    And the user enters password "secret_sauce"
    And the user clicks the login button
    Then the user should be redirected to the inventory page
    When the user adds "Sauce Labs Backpack" to the cart
    And the user clicks on the cart icon
    Then the cart should contain 1 item
    When the user clicks checkout
    And the user fills in checkout information with "John" "Doe" and "10001"
    And the user clicks the continue button
    Then the order total should be correct
    When the user clicks finish
    Then the order confirmation message should be displayed

  @e2e
  Scenario: User browses product detail then adds to cart and checks out
    Given the user is on the login page
    When the user logs in with valid credentials
    And the user clicks on product "Sauce Labs Fleece Jacket"
    Then the product detail page should be displayed
    When the user adds the product to cart from detail page
    And the user goes back to products
    And the user clicks on the cart icon
    Then the cart should contain 1 item
    And "Sauce Labs Fleece Jacket" should be in the cart
    When the user clicks checkout
    And the user fills in checkout information with random data
    And the user clicks the continue button
    And the user clicks finish
    Then the order confirmation message should be displayed

  @e2e
  Scenario: User sorts, adds multiple items, verifies cart, checks out
    Given the user is logged in as "standard_user"
    When the user sorts products by "Price (low to high)"
    Then the products should be sorted by price low to high
    When the user adds "Sauce Labs Bike Light" to the cart
    And the user adds "Sauce Labs Onesie" to the cart
    And the user navigates to the cart
    Then the cart should contain 2 items
    When the user clicks checkout
    And the user fills in checkout information with "Alice" "Walker" and "30301"
    And the user clicks the continue button
    Then the order total should be correct
    When the user clicks finish
    Then the order confirmation message should be displayed
    When the user clicks back to products
    Then the products page should display 6 products

  @e2e
  Scenario: User logs out and cannot access inventory directly
    Given the user is logged in as "standard_user"
    When the user opens the hamburger menu
    And the user clicks logout from the menu
    Then the user should be redirected to the login page after logout
