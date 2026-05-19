package com.saucedemo.utils;

import com.saucedemo.config.ConfigReader;
import com.saucedemo.drivers.DriverManager;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    private static final Logger log = LogManager.getLogger(ScreenshotUtils.class);
    private static final ConfigReader config = ConfigReader.getInstance();

    private ScreenshotUtils() {}

    public static String captureScreenshot(String testName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
            File src = ts.getScreenshotAs(OutputType.FILE);
            String ts2 = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
            String dir = config.getScreenshotPath();
            new File(dir).mkdirs();
            File dest = new File(dir + sanitize(testName) + "_" + ts2 + ".png");
            FileUtils.copyFile(src, dest);
            log.info("Screenshot: {}", dest.getAbsolutePath());
            return dest.getAbsolutePath();
        } catch (IOException | WebDriverException e) {
            log.error("Screenshot failed: {}", e.getMessage());
            return "";
        }
    }

    public static String captureScreenshotAsBase64() {
        try {
            return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) { log.error("Base64 screenshot failed: {}", e.getMessage()); return ""; }
    }

    public static byte[] captureScreenshotAsBytes() {
        try {
            return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) { log.error("Bytes screenshot failed: {}", e.getMessage()); return new byte[0]; }
    }

    private static String sanitize(String n) { return n.replaceAll("[^a-zA-Z0-9_-]", "_"); }
}
