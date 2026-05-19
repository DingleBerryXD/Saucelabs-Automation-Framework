package com.saucedemo.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.saucedemo.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager {

    private static final Logger log = LogManager.getLogger(ExtentReportManager.class);
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testLocal = new ThreadLocal<>();
    private static final ConfigReader config = ConfigReader.getInstance();

    private ExtentReportManager() {}

    public static synchronized ExtentReports getInstance() {
        if (extent == null) initReport();
        return extent;
    }

    private static void initReport() {
        String ts = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String path = "reports/ExtentReport_" + ts + ".html";
        ExtentSparkReporter spark = new ExtentSparkReporter(path);
        spark.config().setTheme(Theme.DARK);
        spark.config().setReportName("SauceLabs Automation Report");
        spark.config().setDocumentTitle("Test Execution Report");
        spark.config().setEncoding("UTF-8");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Browser", config.getBrowser());
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java", System.getProperty("java.version"));
        log.info("Extent Report: {}", path);
    }

    public static synchronized ExtentTest createTest(String name) {
        ExtentTest t = getInstance().createTest(name);
        testLocal.set(t);
        return t;
    }

    public static synchronized ExtentTest createTest(String name, String desc) {
        ExtentTest t = getInstance().createTest(name, desc);
        testLocal.set(t);
        return t;
    }

    public static ExtentTest getTest() { return testLocal.get(); }
    public static void removeTest() { testLocal.remove(); }
    public static synchronized void flushReport() { if (extent != null) extent.flush(); }
    public static void logInfo(String m)    { if (getTest() != null) getTest().info(m); }
    public static void logPass(String m)    { if (getTest() != null) getTest().pass(m); }
    public static void logFail(String m)    { if (getTest() != null) getTest().fail(m); }
    public static void logSkip(String m)    { if (getTest() != null) getTest().skip(m); }
    public static void attachScreenshot(String b64) {
        if (getTest() != null && b64 != null && !b64.isEmpty())
            getTest().addScreenCaptureFromBase64String(b64);
    }
}
