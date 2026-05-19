package com.saucedemo.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Logger log = LogManager.getLogger(ConfigReader.class);
    private static ConfigReader instance;
    private final Properties properties;
    private static final String CONFIG_PATH = "src/test/resources/config/config.properties";

    private ConfigReader() {
        properties = new Properties();
        loadProperties();
    }

    public static synchronized ConfigReader getInstance() {
        if (instance == null) instance = new ConfigReader();
        return instance;
    }

    private void loadProperties() {
        try (InputStream input = new FileInputStream(CONFIG_PATH)) {
            properties.load(input);
            log.info("Configuration loaded from: {}", CONFIG_PATH);
        } catch (IOException e) {
            try (InputStream ci = getClass().getClassLoader().getResourceAsStream("config/config.properties")) {
                if (ci != null) properties.load(ci);
                else throw new RuntimeException("config.properties not found!", e);
            } catch (IOException ex) {
                throw new RuntimeException("Cannot load configuration!", ex);
            }
        }
    }

    public String getProperty(String key) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isEmpty()) return sys;
        return properties.getProperty(key);
    }

    public String getProperty(String key, String defaultValue) {
        String v = getProperty(key);
        return v != null ? v : defaultValue;
    }

    public int getIntProperty(String key, int def) {
        try { return Integer.parseInt(getProperty(key, String.valueOf(def))); }
        catch (NumberFormatException e) { return def; }
    }

    public boolean getBooleanProperty(String key, boolean def) {
        return Boolean.parseBoolean(getProperty(key, String.valueOf(def)));
    }

    public String getBaseUrl()          { return getProperty("base.url"); }
    public String getBrowser()          { return getProperty("browser", "chrome"); }
    public boolean isHeadless()         { return getBooleanProperty("headless", false); }
    public boolean shouldMaximize()     { return getBooleanProperty("browser.maximize", true); }
    public int getImplicitWait()        { return getIntProperty("implicit.wait", 10); }
    public int getExplicitWait()        { return getIntProperty("explicit.wait", 20); }
    public int getPageLoadTimeout()     { return getIntProperty("page.load.timeout", 30); }
    public String getStandardUser()     { return getProperty("standard.user"); }
    public String getLockedUser()       { return getProperty("locked.user"); }
    public String getProblemUser()      { return getProperty("problem.user"); }
    public String getPerformanceUser()  { return getProperty("performance.user"); }
    public String getPassword()         { return getProperty("password"); }
    public boolean isRemoteExecution()  { return getBooleanProperty("remote.execution", false); }
    public String getGridUrl()          { return getProperty("grid.url"); }
    public boolean captureOnFailure()   { return getBooleanProperty("screenshot.on.failure", true); }
    public String getScreenshotPath()   { return getProperty("screenshot.path", "screenshots/"); }
    public int getMaxRetryCount()       { return getIntProperty("max.retry.count", 1); }
    public int getElementTimeout()      { return getIntProperty("element.timeout", 15); }
}
