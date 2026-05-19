package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    @FindBy(css = ".title")                  private WebElement pageTitle;
    @FindBy(css = ".cart_item")              private List<WebElement> cartItems;
    @FindBy(css = ".inventory_item_name")    private List<WebElement> cartItemNames;
    @FindBy(css = ".inventory_item_price")   private List<WebElement> cartItemPrices;
    @FindBy(id = "checkout")                 private WebElement checkoutButton;
    @FindBy(id = "continue-shopping")        private WebElement continueShoppingButton;
    @FindBy(css = ".shopping_cart_badge")    private WebElement cartBadge;
    @FindBy(id = "react-burger-menu-btn")    private WebElement hamburgerMenu;
    @FindBy(id = "logout_sidebar_link")      private WebElement logoutLink;

    public String getPageTitle()    { return getText(pageTitle); }
    public int getCartItemCount()   { return cartItems.size(); }
    public boolean isCartEmpty()    { return cartItems.isEmpty(); }

    public List<String> getCartItemNames() {
        List<String> names = new ArrayList<>();
        cartItemNames.forEach(e -> names.add(e.getText().trim()));
        return names;
    }

    public boolean isProductInCart(String name) {
        return getCartItemNames().stream().anyMatch(n -> n.equalsIgnoreCase(name));
    }

    public CartPage removeItem(String name) {
        String id = "remove-" + name.toLowerCase().replace(" ","-").replace("(","").replace(")","").replace(".","");
        click(waitForElementClickable(By.cssSelector("[data-test='" + id + "']")));
        return this;
    }

    public CartPage removeAllItems() {
        List<WebElement> btns = driver.findElements(By.cssSelector("[data-test^='remove']"));
        while (!btns.isEmpty()) { click(btns.get(0)); btns = driver.findElements(By.cssSelector("[data-test^='remove']")); }
        return this;
    }

    public CheckoutInfoPage proceedToCheckout() { click(checkoutButton); return new CheckoutInfoPage(); }
    public InventoryPage continueShopping()     { click(continueShoppingButton); return new InventoryPage(); }

    public int getCartBadgeCount() {
        try { return Integer.parseInt(getText(cartBadge)); } catch (Exception e) { return 0; }
    }

    public LoginPage logout() { click(hamburgerMenu); click(logoutLink); return new LoginPage(); }

    @Override public String getPageHeaderTitle() { return getText(pageTitle); }
}
