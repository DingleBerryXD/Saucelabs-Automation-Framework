# ============================================================
# Feature: Checkout Flow
# ============================================================

@checkout @regression
Feature: Checkout Functionality
  As a logged-in user
  I want to complete the checkout process
  So that I can place my order successfully

  Background:
    Given the user is logged in as "standard_user"

  # ---- Happy Path ----

  @smoke @e2e
  Scenario: Complete checkout with one item
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user clicks checkout
    And the user fills in checkout information with "John" "Doe" and "12345"
    And the user clicks the continue button
    Then the checkout overview page should be displayed
    And the order summary should contain "Sauce Labs Backpack"
    And the order total should be correct
    When the user clicks finish
    Then the checkout complete page should be displayed
    And the order confirmation message should be displayed
    And the confirmation image should be displayed

  @e2e
  Scenario: Complete checkout with multiple items
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    And the user adds "Sauce Labs Bolt T-Shirt" to the cart
    And the user navigates to the cart
    And the user clicks checkout
    And the user fills in checkout information with "Jane" "Smith" and "90210"
    And the user clicks the continue button
    Then the checkout overview page should be displayed
    And the order total should be correct
    And the order total subtotal and tax should all be displayed
    When the user clicks finish
    Then the order confirmation message should be displayed

  @e2e
  Scenario: Complete checkout with all products
    When the user adds all products to the cart
    And the user navigates to the cart
    And the user clicks checkout
    And the user fills in checkout information with random data
    And the user clicks the continue button
    Then the checkout overview page should be displayed
    And the order total should be correct
    When the user clicks finish
    Then the order confirmation message should be displayed

  # ---- Validation ----

  @negative
  Scenario: Checkout with empty first name
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user clicks checkout
    And the user enters last name "Doe"
    And the user enters postal code "12345"
    And the user clicks continue expecting an error
    Then a checkout error message "Error: First Name is required" should be displayed

  @negative
  Scenario: Checkout with empty last name
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user clicks checkout
    And the user enters first name "John"
    And the user enters postal code "12345"
    And the user clicks continue expecting an error
    Then a checkout error message "Error: Last Name is required" should be displayed

  @negative
  Scenario: Checkout with empty postal code
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user clicks checkout
    And the user enters first name "John"
    And the user enters last name "Doe"
    And the user clicks continue expecting an error
    Then a checkout error message "Error: Postal Code is required" should be displayed

  @negative
  Scenario: Checkout with all fields empty
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user clicks checkout
    And the user clicks continue expecting an error
    Then a checkout error message "Error: First Name is required" should be displayed

  # ---- Cancel ----

  Scenario: Cancel checkout returns to cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user clicks checkout
    And the user cancels checkout
    Then the cart page should be displayed
    And "Sauce Labs Backpack" should be in the cart

  Scenario: Cancel from overview returns to cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user clicks checkout
    And the user fills in checkout information with "John" "Doe" and "12345"
    And the user clicks the continue button
    And the user cancels from the overview page
    Then the cart page should be displayed

  # ---- Post-order ----

  Scenario: Back to products after successful order
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user clicks checkout
    And the user fills in checkout information with "John" "Doe" and "12345"
    And the user clicks the continue button
    And the user clicks finish
    And the user clicks back to products
    Then the products page should display 6 products
