package com.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id = "user-name")            private WebElement usernameField;
    @FindBy(id = "password")             private WebElement passwordField;
    @FindBy(id = "login-button")         private WebElement loginButton;
    @FindBy(css = "[data-test='error']") private WebElement errorMessage;
    @FindBy(css = ".error-button")       private WebElement errorCloseButton;
    @FindBy(css = ".login_logo")         private WebElement loginLogo;

    public LoginPage open() { navigateTo(config.getBaseUrl()); return this; }

    public LoginPage enterUsername(String u) { type(usernameField, u); return this; }
    public LoginPage enterPassword(String p) { type(passwordField, p); return this; }
    public LoginPage clearUsername()         { usernameField.clear(); return this; }
    public LoginPage clearPassword()         { passwordField.clear(); return this; }

    public LoginPage clickLoginButton() { click(loginButton); return this; }

    public InventoryPage login(String username, String password) {
        enterUsername(username); enterPassword(password); clickLoginButton();
        return new InventoryPage();
    }

    public LoginPage loginExpectingFailure(String username, String password) {
        enterUsername(username); enterPassword(password); clickLoginButton();
        return this;
    }

    public LoginPage closeErrorMessage() { click(errorCloseButton); return this; }

    public String getErrorMessage()           { return getText(errorMessage); }
    public boolean isErrorDisplayed()         { return isDisplayed(errorMessage); }
    public boolean isLoginButtonDisplayed()   { return isDisplayed(loginButton); }
    public boolean isUsernameFieldDisplayed() { return isDisplayed(usernameField); }
    public boolean isPasswordFieldDisplayed() { return isDisplayed(passwordField); }
    public boolean isLoginLogoDisplayed()     { return isDisplayed(loginLogo); }

    public boolean isUsernameFieldHighlightedOnError() {
        String c = getAttributeValue(usernameField, "class"); return c != null && c.contains("error");
    }
    public boolean isPasswordFieldHighlightedOnError() {
        String c = getAttributeValue(passwordField, "class"); return c != null && c.contains("error");
    }

    @Override public String getPageHeaderTitle() { return driver.getTitle(); }
}
