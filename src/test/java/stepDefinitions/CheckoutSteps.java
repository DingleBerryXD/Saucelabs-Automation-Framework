package stepDefinitions;

import com.saucedemo.constants.AppConstants;
import com.saucedemo.utils.TestDataGenerator;
import hooks.TestContext;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * CheckoutSteps - Step definitions for the full checkout flow.
 */
public class CheckoutSteps {

    private static final Logger log = LogManager.getLogger(CheckoutSteps.class);
    private final TestContext ctx;

    public CheckoutSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    // ---- When ----

    @When("the user enters first name {string}")
    public void theUserEntersFirstName(String firstName) {
        ctx.getCheckoutInfoPage().enterFirstName(firstName);
    }

    @When("the user enters last name {string}")
    public void theUserEntersLastName(String lastName) {
        ctx.getCheckoutInfoPage().enterLastName(lastName);
    }

    @When("the user enters postal code {string}")
    public void theUserEntersPostalCode(String postalCode) {
        ctx.getCheckoutInfoPage().enterPostalCode(postalCode);
    }

    @When("the user fills in checkout information with {string} {string} and {string}")
    public void theUserFillsInCheckoutInfo(String firstName, String lastName, String postalCode) {
        ctx.getCheckoutInfoPage().fillCustomerInfo(firstName, lastName, postalCode);
        log.info("Filled checkout info: {} {} {}", firstName, lastName, postalCode);
    }

    @When("the user fills in checkout information with random data")
    public void theUserFillsInCheckoutInfoWithRandomData() {
        TestDataGenerator.CustomerInfo info = TestDataGenerator.generateCustomerInfo();
        ctx.getCheckoutInfoPage().fillCustomerInfo(
                info.firstName(), info.lastName(), info.postalCode());
        log.info("Filled checkout with generated data: {}", info);
    }

    @When("the user clicks the continue button")
    public void theUserClicksContinueButton() {
        ctx.getCheckoutInfoPage().clickContinue();
        log.info("Clicked Continue on checkout info");
    }

    @When("the user clicks continue expecting an error")
    public void theUserClicksContinueExpectingError() {
        ctx.getCheckoutInfoPage().clickContinueExpectingError();
    }

    @When("the user cancels checkout")
    public void theUserCancelsCheckout() {
        ctx.getCheckoutInfoPage().clickCancel();
        log.info("Cancelled checkout");
    }

    @When("the user clicks finish")
    public void theUserClicksFinish() {
        ctx.getCheckoutOverviewPage().clickFinish();
        log.info("Clicked Finish button");
    }

    @When("the user cancels from the overview page")
    public void theUserCancelsFromOverviewPage() {
        ctx.getCheckoutOverviewPage().clickCancel();
        log.info("Cancelled from checkout overview");
    }

    @When("the user clicks back to products")
    public void theUserClicksBackToProducts() {
        ctx.getCheckoutCompletePage().clickBackToProducts();
        log.info("Clicked Back to Products from confirmation");
    }

    // ---- Then ----

    @Then("the checkout information page should be displayed")
    public void checkoutInfoPageShouldBeDisplayed() {
        String title = ctx.getCheckoutInfoPage().getPageHeaderTitle();
        Assert.assertEquals(title, AppConstants.CHECKOUT_INFO_TITLE,
                "Checkout info page title mismatch! Actual: " + title);
    }

    @Then("the checkout overview page should be displayed")
    public void checkoutOverviewPageShouldBeDisplayed() {
        String title = ctx.getCheckoutOverviewPage().getPageHeaderTitle();
        Assert.assertEquals(title, AppConstants.CHECKOUT_OVERVIEW_TITLE,
                "Checkout overview page title mismatch! Actual: " + title);
    }

    @Then("the checkout complete page should be displayed")
    public void checkoutCompletePageShouldBeDisplayed() {
        String title = ctx.getCheckoutCompletePage().getPageHeaderTitle();
        Assert.assertEquals(title, AppConstants.CHECKOUT_COMPLETE_TITLE,
                "Checkout complete page title mismatch! Actual: " + title);
    }

    @Then("the order confirmation message should be displayed")
    public void orderConfirmationMessageShouldBeDisplayed() {
        Assert.assertTrue(ctx.getCheckoutCompletePage().isOrderConfirmed(),
                "Order confirmation header not found!");
        String header = ctx.getCheckoutCompletePage().getConfirmationHeader();
        Assert.assertEquals(header, AppConstants.CHECKOUT_COMPLETE_HEADER,
                "Confirmation header mismatch! Actual: " + header);
    }

    @Then("the order summary should contain {string}")
    public void orderSummaryShouldContain(String productName) {
        Assert.assertTrue(ctx.getCheckoutOverviewPage().isProductInOrder(productName),
                productName + " not found in order summary!");
    }

    @Then("the order total should be correct")
    public void theOrderTotalShouldBeCorrect() {
        Assert.assertTrue(ctx.getCheckoutOverviewPage().isTotalCorrect(),
                "Order total does not equal subtotal + tax!");
        log.info("Verified: Total = Subtotal + Tax");
    }

    @Then("a checkout error message {string} should be displayed")
    public void aCheckoutErrorMessageShouldBeDisplayed(String expectedMessage) {
        Assert.assertTrue(ctx.getCheckoutInfoPage().isErrorDisplayed(),
                "Checkout error message not visible!");
        String actual = ctx.getCheckoutInfoPage().getErrorMessage();
        Assert.assertEquals(actual, expectedMessage,
                "Error message mismatch! Expected: " + expectedMessage + " | Actual: " + actual);
    }

    @Then("the order total subtotal and tax should all be displayed")
    public void orderTotalsAllDisplayed() {
        String subtotal = ctx.getCheckoutOverviewPage().getSubtotalText();
        String tax      = ctx.getCheckoutOverviewPage().getTaxText();
        String total    = ctx.getCheckoutOverviewPage().getTotalText();
        Assert.assertFalse(subtotal.isEmpty(), "Subtotal not displayed!");
        Assert.assertFalse(tax.isEmpty(),      "Tax not displayed!");
        Assert.assertFalse(total.isEmpty(),    "Total not displayed!");
        log.info("Summary - {} | {} | {}", subtotal, tax, total);
    }

    @Then("the confirmation image should be displayed")
    public void confirmationImageShouldBeDisplayed() {
        Assert.assertTrue(ctx.getCheckoutCompletePage().isConfirmationImageDisplayed(),
                "Pony express image not displayed on confirmation page!");
    }
}
