package stepDefinitions;

import hooks.TestContext;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * CartSteps - Step definitions for the shopping cart page.
 */
public class CartSteps {

    private static final Logger log = LogManager.getLogger(CartSteps.class);
    private final TestContext ctx;

    public CartSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    // ---- When ----

    @When("the user navigates to the cart")
    public void theUserNavigatesToTheCart() {
        ctx.getInventoryPage().goToCart();
        log.info("Navigated to cart");
    }

    @When("the user removes {string} from the cart")
    public void theUserRemovesFromCart(String productName) {
        ctx.getCartPage().removeItem(productName);
        log.info("Removed {} from cart", productName);
    }

    @When("the user removes all items from the cart")
    public void theUserRemovesAllItemsFromCart() {
        ctx.getCartPage().removeAllItems();
    }

    @When("the user clicks continue shopping")
    public void theUserClicksContinueShopping() {
        ctx.getCartPage().continueShopping();
        log.info("Clicked Continue Shopping");
    }

    @When("the user clicks checkout")
    public void theUserClicksCheckout() {
        ctx.getCartPage().proceedToCheckout();
        log.info("Clicked Checkout button");
    }

    // ---- Then ----

    @Then("the cart page should be displayed")
    public void theCartPageShouldBeDisplayed() {
        String title = ctx.getCartPage().getPageHeaderTitle();
        Assert.assertEquals(title, "Your Cart",
                "Cart page title mismatch! Actual: " + title);
    }

    @Then("the cart should contain {int} item(s)")
    public void theCartShouldContainItems(int expectedCount) {
        int actual = ctx.getCartPage().getCartItemCount();
        Assert.assertEquals(actual, expectedCount,
                "Cart item count mismatch! Expected: " + expectedCount + " | Actual: " + actual);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        Assert.assertTrue(ctx.getCartPage().isCartEmpty(),
                "Cart is not empty! Contains: " + ctx.getCartPage().getCartItemCount() + " item(s)");
    }

    @Then("{string} should be in the cart")
    public void productShouldBeInCart(String productName) {
        Assert.assertTrue(ctx.getCartPage().isProductInCart(productName),
                productName + " not found in cart!");
    }

    @Then("{string} should not be in the cart")
    public void productShouldNotBeInCart(String productName) {
        Assert.assertFalse(ctx.getCartPage().isProductInCart(productName),
                productName + " should not be in cart but is!");
    }

    @Then("the cart badge count should be {int}")
    public void theCartBadgeCountShouldBe(int expectedCount) {
        int actual = ctx.getCartPage().getCartBadgeCount();
        Assert.assertEquals(actual, expectedCount,
                "Cart badge mismatch! Expected: " + expectedCount + " | Actual: " + actual);
    }

    @Then("the user should be back on the inventory page")
    public void userShouldBeBackOnInventoryPage() {
        String url = ctx.getInventoryPage().getCurrentUrl();
        Assert.assertTrue(url.contains("inventory.html"),
                "Not on inventory page! URL: " + url);
    }
}
