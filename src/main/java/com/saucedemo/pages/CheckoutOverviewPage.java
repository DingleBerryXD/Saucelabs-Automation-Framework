package com.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class CheckoutOverviewPage extends BasePage {

    @FindBy(css = ".title")                    private WebElement pageTitle;
    @FindBy(css = ".cart_item")                private List<WebElement> cartItems;
    @FindBy(css = ".inventory_item_name")      private List<WebElement> itemNames;
    @FindBy(css = ".summary_subtotal_label")   private WebElement subtotalLabel;
    @FindBy(css = ".summary_tax_label")        private WebElement taxLabel;
    @FindBy(css = ".summary_total_label")      private WebElement totalLabel;
    @FindBy(id = "finish")                     private WebElement finishButton;
    @FindBy(id = "cancel")                     private WebElement cancelButton;

    public String getPageTitle()  { return getText(pageTitle); }
    public int getOrderItemCount(){ return cartItems.size(); }

    public List<String> getOrderItemNames() {
        List<String> names = new ArrayList<>();
        itemNames.forEach(e -> names.add(e.getText().trim()));
        return names;
    }

    public String getSubtotalText() { return getText(subtotalLabel); }
    public String getTaxText()      { return getText(taxLabel); }
    public String getTotalText()    { return getText(totalLabel); }

    public double getSubtotalAmount() { return Double.parseDouble(getSubtotalText().replace("Item total: $","").trim()); }
    public double getTaxAmount()      { return Double.parseDouble(getTaxText().replace("Tax: $","").trim()); }
    public double getTotalAmount()    { return Double.parseDouble(getTotalText().replace("Total: $","").trim()); }

    public boolean isTotalCorrect() {
        double expected = Math.round((getSubtotalAmount() + getTaxAmount()) * 100.0) / 100.0;
        return expected == getTotalAmount();
    }

    public boolean isProductInOrder(String name) {
        return getOrderItemNames().stream().anyMatch(n -> n.equalsIgnoreCase(name));
    }

    public CheckoutCompletePage clickFinish() { click(finishButton); return new CheckoutCompletePage(); }
    public CartPage clickCancel()             { click(cancelButton); return new CartPage(); }

    @Override public String getPageHeaderTitle() { return getText(pageTitle); }
}
