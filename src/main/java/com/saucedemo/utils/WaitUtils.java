package com.saucedemo.utils;

import com.saucedemo.config.ConfigReader;
import com.saucedemo.drivers.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.function.Function;

public class WaitUtils {

    private static final Logger log = LogManager.getLogger(WaitUtils.class);
    private static final ConfigReader config = ConfigReader.getInstance();

    private WaitUtils() {}

    public static WebDriverWait getWait(int seconds) {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
    }

    public static WebDriverWait getDefaultWait() { return getWait(config.getExplicitWait()); }

    public static void waitForPageLoad() {
        getDefaultWait().until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));
    }

    public static <T> T fluentWait(Function<WebDriver, T> condition, int timeout, int poll) {
        return new FluentWait<>(DriverManager.getDriver())
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofMillis(poll))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .until(condition);
    }

    public static boolean waitForElementCount(By locator, int count, int seconds) {
        try { getWait(seconds).until(d -> d.findElements(locator).size() == count); return true; }
        catch (TimeoutException e) { return false; }
    }

    public static void hardWait(long millis) {
        try { Thread.sleep(millis); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
