package hooks;

import com.saucedemo.pages.*;

/**
 * TestContext - Dependency Injection container shared across all step definitions.
 * Uses PicoContainer (cucumber-picocontainer) for DI - no singleton/static state needed.
 */
public class TestContext {

    // Page Objects - lazily initialized and shared between steps
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;
    private CheckoutInfoPage checkoutInfoPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutCompletePage checkoutCompletePage;

    // Shared test data across steps
    private String currentProductName;
    private double currentProductPrice;
    private String currentUsername;

    // ---- Page Object Accessors ----

    public LoginPage getLoginPage() {
        if (loginPage == null) loginPage = new LoginPage();
        return loginPage;
    }

    public InventoryPage getInventoryPage() {
        if (inventoryPage == null) inventoryPage = new InventoryPage();
        return inventoryPage;
    }

    public ProductDetailPage getProductDetailPage() {
        if (productDetailPage == null) productDetailPage = new ProductDetailPage();
        return productDetailPage;
    }

    public CartPage getCartPage() {
        if (cartPage == null) cartPage = new CartPage();
        return cartPage;
    }

    public CheckoutInfoPage getCheckoutInfoPage() {
        if (checkoutInfoPage == null) checkoutInfoPage = new CheckoutInfoPage();
        return checkoutInfoPage;
    }

    public CheckoutOverviewPage getCheckoutOverviewPage() {
        if (checkoutOverviewPage == null) checkoutOverviewPage = new CheckoutOverviewPage();
        return checkoutOverviewPage;
    }

    public CheckoutCompletePage getCheckoutCompletePage() {
        if (checkoutCompletePage == null) checkoutCompletePage = new CheckoutCompletePage();
        return checkoutCompletePage;
    }

    // ---- Shared Data ----

    public String getCurrentProductName()               { return currentProductName; }
    public void setCurrentProductName(String name)      { this.currentProductName = name; }

    public double getCurrentProductPrice()              { return currentProductPrice; }
    public void setCurrentProductPrice(double price)    { this.currentProductPrice = price; }

    public String getCurrentUsername()                  { return currentUsername; }
    public void setCurrentUsername(String username)     { this.currentUsername = username; }

    public void resetPages() {
        loginPage = null;
        inventoryPage = null;
        productDetailPage = null;
        cartPage = null;
        checkoutInfoPage = null;
        checkoutOverviewPage = null;
        checkoutCompletePage = null;
    }
}
