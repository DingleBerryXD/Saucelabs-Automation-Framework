package com.saucedemo.drivers;

import com.saucedemo.config.ConfigReader;
import com.saucedemo.enums.BrowserType;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverManager {

    private static final Logger log = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static final ConfigReader config = ConfigReader.getInstance();

    private DriverManager() {}

    public static WebDriver initDriver() {
        String browserName = config.getBrowser().toUpperCase();
        BrowserType browserType;
        try { browserType = BrowserType.valueOf(browserName); }
        catch (IllegalArgumentException e) { browserType = BrowserType.CHROME; }

        WebDriver driver = config.isRemoteExecution()
                ? createRemoteDriver(browserType)
                : createLocalDriver(browserType);

        applySettings(driver);
        driverThreadLocal.set(driver);
        log.info("WebDriver initialized: {} | Thread: {}", browserType, Thread.currentThread().getId());
        return driver;
    }

    private static WebDriver createLocalDriver(BrowserType type) {
        return switch (type) {
            case CHROME  -> { WebDriverManager.chromedriver().setup(); yield new ChromeDriver(buildChromeOptions()); }
            case FIREFOX -> { WebDriverManager.firefoxdriver().setup();
                FirefoxOptions fo = new FirefoxOptions();
                if (config.isHeadless()) fo.addArguments("-headless");
                yield new FirefoxDriver(fo); }
            case EDGE    -> { WebDriverManager.edgedriver().setup();
                EdgeOptions eo = new EdgeOptions();
                if (config.isHeadless()) eo.addArguments("--headless=new");
                yield new EdgeDriver(eo); }
            case SAFARI  -> new SafariDriver();
        };
    }

    public static ChromeOptions buildChromeOptions() {
        ChromeOptions o = new ChromeOptions();
        if (config.isHeadless()) { o.addArguments("--headless=new"); o.addArguments("--window-size=1920,1080"); }
        o.addArguments("--disable-notifications","--no-sandbox","--disable-dev-shm-usage",
                "--disable-gpu","--remote-allow-origins=*","--disable-extensions","--disable-infobars");
        Map<String,Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        o.setExperimentalOption("prefs", prefs);
        o.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        o.setExperimentalOption("useAutomationExtension", false);
        return o;
    }

    private static WebDriver createRemoteDriver(BrowserType type) {
        MutableCapabilities caps = (type == BrowserType.FIREFOX) ? new FirefoxOptions() : buildChromeOptions();
        try { return new RemoteWebDriver(new URL(config.getGridUrl()), caps); }
        catch (MalformedURLException e) { throw new RuntimeException("Invalid Grid URL", e); }
    }

    private static void applySettings(WebDriver d) {
        if (config.shouldMaximize()) d.manage().window().maximize();
        d.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));
        d.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(config.getPageLoadTimeout()));
        d.manage().deleteAllCookies();
    }

    public static WebDriver getDriver() {
        WebDriver d = driverThreadLocal.get();
        if (d == null) throw new IllegalStateException("WebDriver not initialized for thread: " + Thread.currentThread().getId());
        return d;
    }

    public static void quitDriver() {
        WebDriver d = driverThreadLocal.get();
        if (d != null) {
            try { d.quit(); log.info("WebDriver quit | Thread: {}", Thread.currentThread().getId()); }
            catch (Exception e) { log.error("Quit error: {}", e.getMessage()); }
            finally { driverThreadLocal.remove(); }
        }
    }

    public static boolean isDriverActive() {
        WebDriver d = driverThreadLocal.get();
        if (d == null) return false;
        try { d.getCurrentUrl(); return true; } catch (Exception e) { return false; }
    }
}
