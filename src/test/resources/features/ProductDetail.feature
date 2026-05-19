# ============================================================
# Feature: Product Detail Page
# ============================================================

@productDetail @regression
Feature: Product Detail Page Functionality
  As a logged-in user
  I want to view individual product details
  So that I can make informed purchasing decisions

  Background:
    Given the user is logged in as "standard_user"

  @smoke
  Scenario: View product detail page for Sauce Labs Backpack
    When the user clicks on product "Sauce Labs Backpack"
    Then the product detail page should be displayed
    And the product name should be "Sauce Labs Backpack"
    And the product image should be displayed

  Scenario: Product price matches listing price
    When the user clicks on product "Sauce Labs Backpack"
    Then the product detail page should be displayed
    And the product price on detail page should match the listing price

  Scenario: Add product to cart from detail page
    When the user clicks on product "Sauce Labs Bike Light"
    And the user adds the product to cart from detail page
    Then the remove button should be visible on detail page

  Scenario: Remove product from cart on detail page
    When the user clicks on product "Sauce Labs Bike Light"
    And the user adds the product to cart from detail page
    And the user removes the product from cart on detail page
    Then the add to cart button should be visible on detail page

  Scenario: Navigate back to products from detail page
    When the user clicks on product "Sauce Labs Backpack"
    And the user goes back to products
    Then the products page should display 6 products

  Scenario Outline: View detail for each product
    When the user clicks on product "<product>"
    Then the product detail page should be displayed
    And the product name should be "<product>"

    Examples:
      | product                           |
      | Sauce Labs Backpack               |
      | Sauce Labs Bike Light             |
      | Sauce Labs Bolt T-Shirt           |
      | Sauce Labs Fleece Jacket          |
      | Sauce Labs Onesie                 |
      | Test.allTheThings() T-Shirt (Red) |
