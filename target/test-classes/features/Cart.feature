# ============================================================
# Feature: Shopping Cart
# ============================================================

@cart @regression
Feature: Shopping Cart Functionality
  As a logged-in user
  I want to manage items in my shopping cart
  So that I can review my selections before checking out

  Background:
    Given the user is logged in as "standard_user"

  @smoke
  Scenario: View cart with one item
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    Then the cart page should be displayed
    And the cart should contain 1 item
    And "Sauce Labs Backpack" should be in the cart

  Scenario: View cart with multiple items
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    And the user navigates to the cart
    Then the cart should contain 2 items
    And "Sauce Labs Backpack" should be in the cart
    And "Sauce Labs Bike Light" should be in the cart

  Scenario: Empty cart is displayed correctly
    When the user navigates to the cart
    Then the cart page should be displayed
    And the cart should be empty

  Scenario: Remove item from cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    And the user navigates to the cart
    And the user removes "Sauce Labs Backpack" from the cart
    Then the cart should contain 1 item
    And "Sauce Labs Backpack" should not be in the cart
    And "Sauce Labs Bike Light" should be in the cart

  Scenario: Remove all items from cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    And the user navigates to the cart
    And the user removes all items from the cart
    Then the cart should be empty

  Scenario: Continue shopping returns to inventory
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user clicks continue shopping
    Then the user should be back on the inventory page
    And the products page should display 6 products

  @smoke
  Scenario: Proceed to checkout from cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user navigates to the cart
    And the user clicks checkout
    Then the checkout information page should be displayed
