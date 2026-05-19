package com.saucedemo.pages;

import com.saucedemo.config.ConfigReader;
import com.saucedemo.drivers.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public abstract class BasePage {

    protected static final Logger log = LogManager.getLogger(BasePage.class);
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected JavascriptExecutor js;
    protected ConfigReader config;

    public BasePage() {
        this.driver  = DriverManager.getDriver();
        this.config  = ConfigReader.getInstance();
        this.wait    = new WebDriverWait(driver, Duration.ofSeconds(config.getExplicitWait()));
        this.actions = new Actions(driver);
        this.js      = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateTo(String url) { log.info("Navigate: {}", url); driver.get(url); }
    public void navigateBack()    { driver.navigate().back(); }
    public void refreshPage()     { driver.navigate().refresh(); }
    public String getCurrentUrl() { return driver.getCurrentUrl(); }
    public String getPageTitle()  { return driver.getTitle(); }

    protected void click(WebElement e) { waitForElementClickable(e); log.debug("Click: {}", e.getTagName()); e.click(); }
    protected void clickJS(WebElement e) { js.executeScript("arguments[0].click();", e); }
    protected void type(WebElement e, String text) { waitForElementVisible(e); e.clear(); e.sendKeys(text); }
    protected String getText(WebElement e) { waitForElementVisible(e); return e.getText().trim(); }
    protected String getAttributeValue(WebElement e, String attr) { waitForElementVisible(e); return e.getAttribute(attr); }

    protected boolean isDisplayed(WebElement e) {
        try { return e.isDisplayed(); } catch (Exception ex) { return false; }
    }
    protected boolean isEnabled(WebElement e) {
        try { return e.isEnabled(); } catch (Exception ex) { return false; }
    }

    protected WebElement waitForElementVisible(WebElement e)  { return wait.until(ExpectedConditions.visibilityOf(e)); }
    protected WebElement waitForElementVisible(By loc)        { return wait.until(ExpectedConditions.visibilityOfElementLocated(loc)); }
    protected WebElement waitForElementClickable(WebElement e){ return wait.until(ExpectedConditions.elementToBeClickable(e)); }
    protected WebElement waitForElementClickable(By loc)      { return wait.until(ExpectedConditions.elementToBeClickable(loc)); }
    protected boolean waitForUrlContains(String s)            { return wait.until(ExpectedConditions.urlContains(s)); }
    protected List<WebElement> waitForAllElementsVisible(By l){ return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(l)); }

    protected void selectByVisibleText(WebElement dd, String text) { waitForElementVisible(dd); new Select(dd).selectByVisibleText(text); }
    protected void selectByValue(WebElement dd, String val)        { waitForElementVisible(dd); new Select(dd).selectByValue(val); }
    protected String getSelectedOption(WebElement dd)              { return new Select(dd).getFirstSelectedOption().getText(); }

    protected void scrollToElement(WebElement e) { js.executeScript("arguments[0].scrollIntoView({block:'center'});", e); }
    protected void scrollToTop()    { js.executeScript("window.scrollTo(0,0);"); }
    protected void scrollToBottom() { js.executeScript("window.scrollTo(0,document.body.scrollHeight);"); }
    protected void highlightElement(WebElement e) { js.executeScript("arguments[0].style.border='3px solid red';", e); }
    protected Object executeScript(String s, Object... a) { return js.executeScript(s, a); }

    protected void hoverOver(WebElement e)    { waitForElementVisible(e); actions.moveToElement(e).perform(); }
    protected void doubleClick(WebElement e)  { waitForElementClickable(e); actions.doubleClick(e).perform(); }
    protected void rightClick(WebElement e)   { waitForElementClickable(e); actions.contextClick(e).perform(); }
    protected void dragAndDrop(WebElement s, WebElement t) { actions.dragAndDrop(s, t).perform(); }

    protected void switchToFrame(WebElement f)  { wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(f)); }
    protected void switchToDefaultContent()     { driver.switchTo().defaultContent(); }

    protected Alert waitForAlert() { return wait.until(ExpectedConditions.alertIsPresent()); }
    protected void acceptAlert()   { waitForAlert().accept(); }
    protected void dismissAlert()  { waitForAlert().dismiss(); }
    protected String getAlertText(){ return waitForAlert().getText(); }

    protected WebElement findElement(By loc)        { return driver.findElement(loc); }
    protected List<WebElement> findElements(By loc) { return driver.findElements(loc); }
    protected boolean isElementPresent(By loc)      { return !driver.findElements(loc).isEmpty(); }

    protected void waitForPageLoad() {
        wait.until(d -> js.executeScript("return document.readyState").equals("complete"));
    }

    protected void staticWait(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public abstract String getPageHeaderTitle();
}
