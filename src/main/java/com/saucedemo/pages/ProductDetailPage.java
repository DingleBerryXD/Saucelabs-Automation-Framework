package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailPage extends BasePage {

    @FindBy(css = ".inventory_details_name")  private WebElement productName;
    @FindBy(css = ".inventory_details_desc")  private WebElement productDescription;
    @FindBy(css = ".inventory_details_price") private WebElement productPrice;
    @FindBy(css = ".inventory_details_img")   private WebElement productImage;
    @FindBy(css = "[data-test^='add-to-cart']") private WebElement addToCartButton;
    @FindBy(css = "[data-test^='remove']")   private WebElement removeButton;
    @FindBy(id = "back-to-products")          private WebElement backButton;
    @FindBy(css = ".shopping_cart_link")      private WebElement cartIcon;
    @FindBy(css = ".shopping_cart_badge")     private WebElement cartBadge;
    @FindBy(css = ".title")                   private WebElement pageHeader;

    public String getProductName()        { return getText(productName); }
    public String getProductDescription() { return getText(productDescription); }
    public String getProductPrice()       { return getText(productPrice); }
    public double getProductPriceAsDouble() { return Double.parseDouble(getText(productPrice).replace("$","")); }
    public boolean isProductImageDisplayed() { return isDisplayed(productImage); }

    public ProductDetailPage addToCart()      { click(addToCartButton); return this; }
    public ProductDetailPage removeFromCart() { click(removeButton); return this; }

    public boolean isAddToCartButtonDisplayed() { return isElementPresent(By.cssSelector("[data-test^='add-to-cart']")); }
    public boolean isRemoveButtonDisplayed()    { return isElementPresent(By.cssSelector("[data-test^='remove']")); }

    public InventoryPage goBackToProducts() { click(backButton); return new InventoryPage(); }
    public CartPage goToCart() { click(cartIcon); return new CartPage(); }

    public int getCartBadgeCount() {
        try { return Integer.parseInt(getText(cartBadge)); } catch (Exception e) { return 0; }
    }

    @Override public String getPageHeaderTitle() { return getText(pageHeader); }
}
