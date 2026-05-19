package com.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutInfoPage extends BasePage {

    @FindBy(css = ".title")               private WebElement pageTitle;
    @FindBy(id = "first-name")            private WebElement firstNameField;
    @FindBy(id = "last-name")             private WebElement lastNameField;
    @FindBy(id = "postal-code")           private WebElement postalCodeField;
    @FindBy(id = "continue")              private WebElement continueButton;
    @FindBy(id = "cancel")                private WebElement cancelButton;
    @FindBy(css = "[data-test='error']") private WebElement errorMessage;
    @FindBy(css = ".error-button")        private WebElement errorCloseButton;

    public CheckoutInfoPage enterFirstName(String v) { type(firstNameField, v); return this; }
    public CheckoutInfoPage enterLastName(String v)  { type(lastNameField, v); return this; }
    public CheckoutInfoPage enterPostalCode(String v){ type(postalCodeField, v); return this; }

    public CheckoutInfoPage fillCustomerInfo(String fn, String ln, String zip) {
        enterFirstName(fn); enterLastName(ln); enterPostalCode(zip); return this;
    }

    public CheckoutOverviewPage clickContinue() { click(continueButton); return new CheckoutOverviewPage(); }
    public CheckoutInfoPage clickContinueExpectingError() { click(continueButton); return this; }
    public CartPage clickCancel() { click(cancelButton); return new CartPage(); }
    public CheckoutInfoPage closeError() { click(errorCloseButton); return this; }

    public String getErrorMessage()  { return getText(errorMessage); }
    public boolean isErrorDisplayed(){ return isDisplayed(errorMessage); }
    public String getPageTitle()     { return getText(pageTitle); }

    @Override public String getPageHeaderTitle() { return getText(pageTitle); }
}
