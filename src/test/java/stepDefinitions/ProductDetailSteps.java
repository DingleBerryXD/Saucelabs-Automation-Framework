package stepDefinitions;

import hooks.TestContext;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * ProductDetailSteps - Step definitions for the product detail page.
 */
public class ProductDetailSteps {

    private static final Logger log = LogManager.getLogger(ProductDetailSteps.class);
    private final TestContext ctx;

    public ProductDetailSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    // ---- Then ----

    @Then("the product detail page should be displayed")
    public void productDetailPageShouldBeDisplayed() {
        String url = ctx.getProductDetailPage().getCurrentUrl();
        Assert.assertTrue(url.contains("inventory-item.html"),
                "Not on product detail page! URL: " + url);
    }

    @Then("the product name should be {string}")
    public void productNameShouldBe(String expectedName) {
        String actual = ctx.getProductDetailPage().getProductName();
        Assert.assertEquals(actual, expectedName,
                "Product name mismatch! Expected: " + expectedName + " | Actual: " + actual);
    }

    @Then("the product image should be displayed")
    public void productImageShouldBeDisplayed() {
        Assert.assertTrue(ctx.getProductDetailPage().isProductImageDisplayed(),
                "Product image not displayed on detail page!");
    }

    @Then("the product price on detail page should match the listing price")
    public void productPriceShouldMatchListingPrice() {
        double detailPrice  = ctx.getProductDetailPage().getProductPriceAsDouble();
        double listingPrice = ctx.getCurrentProductPrice();
        Assert.assertEquals(detailPrice, listingPrice,
                "Price mismatch! Listing: $" + listingPrice + " | Detail: $" + detailPrice);
        log.info("Price verified: ${}", detailPrice);
    }

    // ---- When ----

    @When("the user adds the product to cart from detail page")
    public void theUserAddsProductFromDetailPage() {
        ctx.getProductDetailPage().addToCart();
    }

    @When("the user removes the product from cart on detail page")
    public void theUserRemovesProductFromDetailPage() {
        ctx.getProductDetailPage().removeFromCart();
    }

    @When("the user goes back to products")
    public void theUserGoesBackToProducts() {
        ctx.getProductDetailPage().goBackToProducts();
        log.info("Navigated back to products");
    }

    @Then("the add to cart button should be visible on detail page")
    public void addToCartButtonShouldBeVisible() {
        Assert.assertTrue(ctx.getProductDetailPage().isAddToCartButtonDisplayed(),
                "Add to cart button not visible on detail page!");
    }

    @Then("the remove button should be visible on detail page")
    public void removeButtonShouldBeVisible() {
        Assert.assertTrue(ctx.getProductDetailPage().isRemoveButtonDisplayed(),
                "Remove button not visible on detail page!");
    }
}
