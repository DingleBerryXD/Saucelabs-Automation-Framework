package stepDefinitions;

import com.saucedemo.enums.SortOrder;
import hooks.TestContext;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.util.List;

/**
 * InventorySteps - Step definitions for the products/inventory page.
 */
public class InventorySteps {

    private static final Logger log = LogManager.getLogger(InventorySteps.class);
    private final TestContext ctx;

    public InventorySteps(TestContext ctx) {
        this.ctx = ctx;
    }

    // ---- Given ----

    @Given("the inventory page is displayed")
    public void theInventoryPageIsDisplayed() {
        String currentUrl = ctx.getInventoryPage().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"),
                "Not on inventory page! URL: " + currentUrl);
    }

    // ---- When ----

    @When("the user adds {string} to the cart")
    public void theUserAddsProductToCart(String productName) {
        ctx.getInventoryPage().addProductToCart(productName);
        ctx.setCurrentProductName(productName);
        log.info("Added product to cart: {}", productName);
    }

    @When("the user removes {string} from the cart on inventory page")
    public void theUserRemovesProductFromCart(String productName) {
        ctx.getInventoryPage().removeProductFromCart(productName);
        log.info("Removed product from cart on inventory: {}", productName);
    }

    @When("the user adds all products to the cart")
    public void theUserAddsAllProductsToCart() {
        ctx.getInventoryPage().addAllProductsToCart();
    }

    @When("the user sorts products by {string}")
    public void theUserSortsProductsBy(String sortOption) {
        ctx.getInventoryPage().sortBy(sortOption);
        log.info("Sorted by: {}", sortOption);
    }

    @When("the user clicks on product {string}")
    public void theUserClicksOnProduct(String productName) {
        double price = Double.parseDouble(
                ctx.getInventoryPage()
                   .getProductPriceByName(productName)
                   .replace("$", ""));
        ctx.setCurrentProductPrice(price);
        ctx.setCurrentProductName(productName);
        ctx.getInventoryPage().clickOnProduct(productName);
        log.info("Clicked on product: {}", productName);
    }

    @When("the user clicks on the cart icon")
    public void theUserClicksOnCartIcon() {
        ctx.getInventoryPage().goToCart();
        log.info("Navigated to cart");
    }

    @When("the user opens the hamburger menu")
    public void theUserOpensHamburgerMenu() {
        ctx.getInventoryPage().openSidebarMenu();
    }

    @When("the user clicks logout from the menu")
    public void theUserClicksLogout() {
        ctx.getInventoryPage().clickLogout();
        log.info("Logged out via hamburger menu");
    }

    @When("the user resets the app state")
    public void theUserResetsAppState() {
        ctx.getInventoryPage().clickResetAppState();
        log.info("Reset app state");
    }

    // ---- Then ----

    @Then("the products page should display {int} products")
    public void theProductsPageShouldDisplay(int expectedCount) {
        int actual = ctx.getInventoryPage().getProductCount();
        Assert.assertEquals(actual, expectedCount,
                "Product count mismatch! Expected: " + expectedCount + " | Actual: " + actual);
    }

    @Then("the cart badge should show {int}")
    public void theCartBadgeShouldShow(int expectedCount) {
        int actual = ctx.getInventoryPage().getCartBadgeCount();
        Assert.assertEquals(actual, expectedCount,
                "Cart badge count mismatch! Expected: " + expectedCount + " | Actual: " + actual);
    }

    @Then("the cart badge should not be visible")
    public void theCartBadgeShouldNotBeVisible() {
        Assert.assertFalse(ctx.getInventoryPage().isCartBadgeDisplayed(),
                "Cart badge should not be displayed!");
    }

    @Then("the products should be sorted alphabetically A to Z")
    public void productsSortedAToZ() {
        List<String> names = ctx.getInventoryPage().getAllProductNames();
        List<String> sorted = names.stream().sorted().toList();
        Assert.assertEquals(names, sorted, "Products not sorted A to Z!");
        log.info("Verified A-Z sort for {} products", names.size());
    }

    @Then("the products should be sorted alphabetically Z to A")
    public void productsSortedZToA() {
        List<String> names = ctx.getInventoryPage().getAllProductNames();
        List<String> sorted = names.stream().sorted(java.util.Comparator.reverseOrder()).toList();
        Assert.assertEquals(names, sorted, "Products not sorted Z to A!");
    }

    @Then("the products should be sorted by price low to high")
    public void productsSortedByPriceLowToHigh() {
        List<Double> prices = ctx.getInventoryPage().getAllProductPrices();
        List<Double> sorted = prices.stream().sorted().toList();
        Assert.assertEquals(prices, sorted, "Products not sorted by price low to high!");
        log.info("Verified price low-to-high sort");
    }

    @Then("the products should be sorted by price high to low")
    public void productsSortedByPriceHighToLow() {
        List<Double> prices = ctx.getInventoryPage().getAllProductPrices();
        List<Double> sorted = prices.stream().sorted(java.util.Comparator.reverseOrder()).toList();
        Assert.assertEquals(prices, sorted, "Products not sorted by price high to low!");
    }

    @Then("{string} should show as added to cart")
    public void productShouldShowAsAddedToCart(String productName) {
        Assert.assertTrue(ctx.getInventoryPage().isProductAddedToCart(productName),
                productName + " does not show Remove button - not added to cart!");
    }

    @Then("the user should be redirected to the login page after logout")
    public void theUserShouldBeRedirectedToLoginPage() {
        String url = ctx.getLoginPage().getCurrentUrl();
        Assert.assertTrue(url.contains("saucedemo.com") && !url.contains("inventory"),
                "Expected login page URL but got: " + url);
    }

    @Then("the active sort option should be {string}")
    public void theActiveSortOptionShouldBe(String expectedOption) {
        String actual = ctx.getInventoryPage().getActiveSortOption();
        Assert.assertEquals(actual, expectedOption,
                "Sort option mismatch! Expected: " + expectedOption + " | Actual: " + actual);
    }
}
