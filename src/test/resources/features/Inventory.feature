# ============================================================
# Feature: Inventory / Products Page
# ============================================================

@inventory @regression
Feature: Inventory Page Functionality
  As a logged-in user
  I want to browse and interact with the products page
  So that I can find and add products to my cart

  Background:
    Given the user is logged in as "standard_user"

  # ---- Display ----

  @smoke
  Scenario: Inventory page displays all 6 products
    Then the products page should display 6 products

  # ---- Sorting ----

  @sorting
  Scenario: Sort products by Name A to Z
    When the user sorts products by "Name (A to Z)"
    Then the products should be sorted alphabetically A to Z
    And the active sort option should be "Name (A to Z)"

  @sorting
  Scenario: Sort products by Name Z to A
    When the user sorts products by "Name (Z to A)"
    Then the products should be sorted alphabetically Z to A

  @sorting
  Scenario: Sort products by price low to high
    When the user sorts products by "Price (low to high)"
    Then the products should be sorted by price low to high

  @sorting
  Scenario: Sort products by price high to low
    When the user sorts products by "Price (high to low)"
    Then the products should be sorted by price high to low

  # ---- Add to Cart ----

  @cart @smoke
  Scenario: Add a single product to the cart
    When the user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should show 1
    And "Sauce Labs Backpack" should show as added to cart

  @cart
  Scenario: Add multiple products to the cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    And the user adds "Sauce Labs Bolt T-Shirt" to the cart
    Then the cart badge should show 3

  @cart
  Scenario: Add all products to the cart
    When the user adds all products to the cart
    Then the cart badge should show 6

  @cart
  Scenario: Remove a product from the cart on inventory page
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    And the user removes "Sauce Labs Backpack" from the cart on inventory page
    Then the cart badge should show 1

  @cart
  Scenario: Cart badge is not visible when cart is empty
    Then the cart badge should not be visible

  # ---- Navigation ----

  @navigation
  Scenario: Navigate to cart from inventory page
    When the user adds "Sauce Labs Fleece Jacket" to the cart
    And the user clicks on the cart icon
    Then the cart page should be displayed

  @navigation
  Scenario: Click on a product to view its details
    When the user clicks on product "Sauce Labs Backpack"
    Then the product detail page should be displayed

  # ---- Logout ----

  @logout
  Scenario: Logout via hamburger menu
    When the user opens the hamburger menu
    And the user clicks logout from the menu
    Then the user should be redirected to the login page after logout

  # ---- Reset ----

  @reset
  Scenario: Reset app state clears cart
    When the user adds "Sauce Labs Backpack" to the cart
    And the user adds "Sauce Labs Bike Light" to the cart
    And the user resets the app state
    Then the cart badge should not be visible
