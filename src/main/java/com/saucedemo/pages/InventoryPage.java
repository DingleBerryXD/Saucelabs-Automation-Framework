package com.saucedemo.pages;

import com.saucedemo.enums.SortOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {

    @FindBy(css = ".title")                      private WebElement pageTitle;
    @FindBy(css = ".product_sort_container")     private WebElement sortDropdown;
    @FindBy(css = ".inventory_item")             private List<WebElement> inventoryItems;
    @FindBy(css = ".inventory_item_name")        private List<WebElement> productNames;
    @FindBy(css = ".inventory_item_price")       private List<WebElement> productPrices;
    @FindBy(css = ".inventory_item_img img")     private List<WebElement> productImages;
    @FindBy(css = ".shopping_cart_link")         private WebElement cartIcon;
    @FindBy(css = ".shopping_cart_badge")        private WebElement cartBadge;
    @FindBy(id = "react-burger-menu-btn")        private WebElement hamburgerMenu;
    @FindBy(id = "logout_sidebar_link")          private WebElement sidebarLogoutLink;
    @FindBy(id = "reset_sidebar_link")           private WebElement sidebarResetLink;
    @FindBy(id = "inventory_sidebar_link")       private WebElement sidebarInventoryLink;
    @FindBy(css = ".bm-menu-wrap")               private WebElement sidebarMenu;

    public String getPageTitle()    { return getText(pageTitle); }
    public int getProductCount()    { return inventoryItems.size(); }

    public InventoryPage sortBy(SortOrder s) { selectByValue(sortDropdown, s.getValue()); return this; }
    public InventoryPage sortBy(String text) { selectByVisibleText(sortDropdown, text); return this; }
    public String getActiveSortOption()      { return getSelectedOption(sortDropdown); }

    public List<String> getAllProductNames() {
        List<String> names = new ArrayList<>();
        productNames.forEach(e -> names.add(e.getText().trim()));
        return names;
    }

    public List<Double> getAllProductPrices() {
        List<Double> prices = new ArrayList<>();
        productPrices.forEach(e -> prices.add(Double.parseDouble(e.getText().replace("$","").trim())));
        return prices;
    }

    private String buildDataTestId(String prefix, String productName) {
        return prefix + productName.toLowerCase()
                .replace(" ","-").replace("(","").replace(")","").replace(".","");
    }

    public InventoryPage addProductToCart(String name) {
        click(waitForElementClickable(By.cssSelector("[data-test='" + buildDataTestId("add-to-cart-", name) + "']")));
        log.info("Added to cart: {}", name); return this;
    }

    public InventoryPage removeProductFromCart(String name) {
        click(waitForElementClickable(By.cssSelector("[data-test='" + buildDataTestId("remove-", name) + "']")));
        return this;
    }

    public InventoryPage addAllProductsToCart() {
        List<WebElement> btns = driver.findElements(By.cssSelector(".btn_primary.btn_inventory, [data-test^='add-to-cart']"));
        btns.forEach(b -> { scrollToElement(b); click(b); });
        return this;
    }

    public boolean isProductAddedToCart(String name) {
        return isElementPresent(By.cssSelector("[data-test='" + buildDataTestId("remove-", name) + "']"));
    }

    public int getCartBadgeCount() {
        try { return Integer.parseInt(getText(cartBadge)); } catch (Exception e) { return 0; }
    }

    public boolean isCartBadgeDisplayed() { return isElementPresent(By.cssSelector(".shopping_cart_badge")); }

    public ProductDetailPage clickOnProduct(String name) {
        WebElement el = productNames.stream().filter(e -> e.getText().trim().equalsIgnoreCase(name))
                .findFirst().orElseThrow(() -> new RuntimeException("Product not found: " + name));
        click(el); return new ProductDetailPage();
    }

    public CartPage goToCart() { click(cartIcon); return new CartPage(); }

    public InventoryPage openSidebarMenu() {
        click(hamburgerMenu); waitForElementVisible(sidebarMenu); return this;
    }

    public LoginPage clickLogout() { openSidebarMenu(); click(sidebarLogoutLink); return new LoginPage(); }
    public InventoryPage clickResetAppState() { openSidebarMenu(); click(sidebarResetLink); return this; }

    public String getProductPriceByName(String name) {
        for (WebElement item : inventoryItems) {
            if (item.findElement(By.cssSelector(".inventory_item_name")).getText().trim().equalsIgnoreCase(name))
                return item.findElement(By.cssSelector(".inventory_item_price")).getText().trim();
        }
        throw new RuntimeException("Product not found: " + name);
    }

    @Override public String getPageHeaderTitle() { return getText(pageTitle); }
}
