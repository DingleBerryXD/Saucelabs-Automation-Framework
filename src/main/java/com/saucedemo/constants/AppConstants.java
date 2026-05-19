package com.saucedemo.constants;

public final class AppConstants {
    private AppConstants() {}
    public static final String BASE_URL              = "https://www.saucedemo.com/";
    public static final String INVENTORY_URL         = BASE_URL + "inventory.html";
    public static final String CART_URL              = BASE_URL + "cart.html";
    public static final String CHECKOUT_STEP1_URL    = BASE_URL + "checkout-step-one.html";
    public static final String CHECKOUT_STEP2_URL    = BASE_URL + "checkout-step-two.html";
    public static final String CHECKOUT_COMPLETE_URL = BASE_URL + "checkout-complete.html";
    public static final String INVENTORY_TITLE           = "Products";
    public static final String CART_TITLE                = "Your Cart";
    public static final String CHECKOUT_INFO_TITLE       = "Checkout: Your Information";
    public static final String CHECKOUT_OVERVIEW_TITLE   = "Checkout: Overview";
    public static final String CHECKOUT_COMPLETE_TITLE   = "Checkout: Complete!";
    public static final String ERROR_USERNAME_REQUIRED   = "Epic sadface: Username is required";
    public static final String ERROR_PASSWORD_REQUIRED   = "Epic sadface: Password is required";
    public static final String ERROR_INVALID_CREDENTIALS = "Epic sadface: Username and password do not match any user in this service";
    public static final String ERROR_LOCKED_USER         = "Epic sadface: Sorry, this user has been locked out.";
    public static final String ERROR_FIRST_NAME_REQUIRED  = "Error: First Name is required";
    public static final String ERROR_LAST_NAME_REQUIRED   = "Error: Last Name is required";
    public static final String ERROR_POSTAL_CODE_REQUIRED = "Error: Postal Code is required";
    public static final String CHECKOUT_COMPLETE_HEADER  = "Thank you for your order!";
    public static final String PRODUCT_BACKPACK      = "Sauce Labs Backpack";
    public static final String PRODUCT_BIKE_LIGHT    = "Sauce Labs Bike Light";
    public static final String PRODUCT_BOLT_SHIRT    = "Sauce Labs Bolt T-Shirt";
    public static final String PRODUCT_FLEECE_JACKET = "Sauce Labs Fleece Jacket";
    public static final String PRODUCT_ONESIE        = "Sauce Labs Onesie";
    public static final String PRODUCT_RED_SHIRT     = "Test.allTheThings() T-Shirt (Red)";
    public static final int    TOTAL_PRODUCTS        = 6;
    public static final int    SHORT_WAIT            = 5;
    public static final int    MEDIUM_WAIT           = 10;
    public static final int    LONG_WAIT             = 20;
    public static final String TESTDATA_EXCEL        = "src/test/resources/testdata/TestData.xlsx";
    public static final String TESTDATA_JSON         = "src/test/resources/testdata/testdata.json";
    public static final String SCREENSHOT_DIR        = "screenshots/";
    public static final String DATE_FORMAT           = "yyyy-MM-dd_HH-mm-ss";
    public static final String REMOVE_BUTTON_TEXT    = "Remove";
    public static final String ADD_TO_CART_TEXT      = "Add to cart";
}
