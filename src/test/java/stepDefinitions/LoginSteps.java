package stepDefinitions;

import com.saucedemo.config.ConfigReader;
import com.saucedemo.constants.AppConstants;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import hooks.TestContext;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * LoginSteps - Step definitions for all login-related scenarios.
 */
public class LoginSteps {

    private static final Logger log = LogManager.getLogger(LoginSteps.class);
    private final TestContext ctx;
    private final ConfigReader config = ConfigReader.getInstance();
    private LoginPage loginPage;

    public LoginSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    // ---- Given ----

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage = ctx.getLoginPage();
        loginPage.open();
        log.info("Opened login page");
    }

    @Given("the user is logged in as {string}")
    public void theUserIsLoggedInAs(String userType) {
        loginPage = ctx.getLoginPage();
        loginPage.open();
        String username = resolveUsername(userType);
        String password = config.getPassword();
        ctx.setCurrentUsername(username);
        loginPage.login(username, password);
        log.info("Logged in as: {}", username);
    }

    @Given("the user is logged in as standard user")
    public void theUserIsLoggedInAsStandardUser() {
        theUserIsLoggedInAs("standard_user");
    }

    // ---- When ----

    @When("the user enters username {string}")
    public void theUserEntersUsername(String username) {
        ctx.getLoginPage().enterUsername(username);
    }

    @When("the user enters password {string}")
    public void theUserEntersPassword(String password) {
        ctx.getLoginPage().enterPassword(password);
    }

    @When("the user clicks the login button")
    public void theUserClicksTheLoginButton() {
        ctx.getLoginPage().clickLoginButton();
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWith(String username, String password) {
        ctx.getLoginPage().loginExpectingFailure(username, password);
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        String username = config.getStandardUser();
        String password = config.getPassword();
        ctx.getLoginPage().login(username, password);
    }

    @When("the user clicks the error close button")
    public void theUserClicksTheErrorCloseButton() {
        ctx.getLoginPage().closeErrorMessage();
    }

    @When("the user clears the username field")
    public void theUserClearsUsernameField() {
        ctx.getLoginPage().clearUsername();
    }

    @When("the user clears the password field")
    public void theUserClearsPasswordField() {
        ctx.getLoginPage().clearPassword();
    }

    // ---- Then ----

    @Then("the user should be redirected to the inventory page")
    public void theUserShouldBeRedirectedToInventoryPage() {
        String currentUrl = ctx.getInventoryPage().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"),
                "Expected inventory page URL but got: " + currentUrl);
        log.info("Redirected to inventory page: {}", currentUrl);
    }

    @Then("the page title should be {string}")
    public void thePageTitleShouldBe(String expectedTitle) {
        String actual = ctx.getInventoryPage().getPageHeaderTitle();
        Assert.assertEquals(actual, expectedTitle,
                "Page title mismatch! Expected: " + expectedTitle + " | Actual: " + actual);
    }

    @Then("an error message {string} should be displayed")
    public void anErrorMessageShouldBeDisplayed(String expectedMessage) {
        loginPage = ctx.getLoginPage();
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message not visible!");
        String actual = loginPage.getErrorMessage();
        Assert.assertEquals(actual, expectedMessage,
                "Error message mismatch! Expected: " + expectedMessage + " | Actual: " + actual);
    }

    @Then("the error message should contain {string}")
    public void theErrorMessageShouldContain(String expectedText) {
        loginPage = ctx.getLoginPage();
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message not visible!");
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedText),
                "Error message does not contain: " + expectedText);
    }

    @Then("the error message should disappear")
    public void theErrorMessageShouldDisappear() {
        Assert.assertFalse(ctx.getLoginPage().isErrorDisplayed(),
                "Error message still displayed after close!");
    }

    @Then("the login page should still be displayed")
    public void theLoginPageShouldStillBeDisplayed() {
        Assert.assertTrue(ctx.getLoginPage().isLoginButtonDisplayed(),
                "Login button not visible - user may have been redirected!");
    }

    @Then("the username and password fields should be highlighted in red")
    public void theFieldsShouldBeHighlightedInRed() {
        loginPage = ctx.getLoginPage();
        Assert.assertTrue(loginPage.isUsernameFieldHighlightedOnError(),
                "Username field not highlighted on error!");
        Assert.assertTrue(loginPage.isPasswordFieldHighlightedOnError(),
                "Password field not highlighted on error!");
    }

    @Then("the login logo should be displayed")
    public void theLoginLogoShouldBeDisplayed() {
        Assert.assertTrue(ctx.getLoginPage().isLoginLogoDisplayed(),
                "Login logo is not displayed!");
    }

    @Then("the login button should be displayed")
    public void theLoginButtonShouldBeDisplayed() {
        Assert.assertTrue(ctx.getLoginPage().isLoginButtonDisplayed(),
                "Login button is not displayed!");
    }

    // ---- Helpers ----

    private String resolveUsername(String userType) {
        return switch (userType.toLowerCase().replace(" ", "_")) {
            case "standard_user"            -> config.getStandardUser();
            case "locked_out_user"          -> config.getLockedUser();
            case "problem_user"             -> config.getProblemUser();
            case "performance_glitch_user"  -> config.getPerformanceUser();
            default                         -> userType;
        };
    }
}
