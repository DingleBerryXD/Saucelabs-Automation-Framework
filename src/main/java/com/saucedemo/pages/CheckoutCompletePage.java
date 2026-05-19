package com.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutCompletePage extends BasePage {

    @FindBy(css = ".title")           private WebElement pageTitle;
    @FindBy(css = ".complete-header") private WebElement confirmationHeader;
    @FindBy(css = ".complete-text")   private WebElement confirmationText;
    @FindBy(css = ".pony_express")    private WebElement ponyImage;
    @FindBy(id = "back-to-products")  private WebElement backButton;

    public String getPageTitle()           { return getText(pageTitle); }
    public String getConfirmationHeader()  { return getText(confirmationHeader); }
    public String getConfirmationText()    { return getText(confirmationText); }
    public boolean isConfirmationImageDisplayed() { return isDisplayed(ponyImage); }

    public boolean isOrderConfirmed() {
        return getConfirmationHeader().contains("Thank you for your order!");
    }

    public InventoryPage clickBackToProducts() { click(backButton); return new InventoryPage(); }

    @Override public String getPageHeaderTitle() { return getText(pageTitle); }
}
