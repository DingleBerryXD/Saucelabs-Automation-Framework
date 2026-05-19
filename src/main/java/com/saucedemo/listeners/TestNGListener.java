package com.saucedemo.listeners;

import com.saucedemo.config.ConfigReader;
import com.saucedemo.utils.ExtentReportManager;
import com.saucedemo.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.*;

public class TestNGListener implements ITestListener, ISuiteListener {

    private static final Logger log = LogManager.getLogger(TestNGListener.class);
    private static final ConfigReader config = ConfigReader.getInstance();

    @Override public void onStart(ISuite s)   { log.info("=== SUITE STARTED: {} ===", s.getName()); ExtentReportManager.getInstance(); }
    @Override public void onFinish(ISuite s)  { log.info("=== SUITE FINISHED: {} ===", s.getName()); ExtentReportManager.flushReport(); }

    @Override
    public void onTestStart(ITestResult r) {
        log.info(">>> TEST: {}", r.getName());
        ExtentReportManager.createTest(r.getName(), r.getMethod().getDescription());
    }

    @Override
    public void onTestSuccess(ITestResult r) {
        log.info("<<< PASS: {}", r.getName());
        ExtentReportManager.logPass("PASSED: " + r.getName());
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult r) {
        log.error("<<< FAIL: {} | {}", r.getName(), r.getThrowable().getMessage());
        ExtentReportManager.logFail("FAILED: " + r.getName());
        ExtentReportManager.logFail(r.getThrowable().getMessage());
        if (config.captureOnFailure()) {
            try {
                String b64 = ScreenshotUtils.captureScreenshotAsBase64();
                ExtentReportManager.attachScreenshot(b64);
                ScreenshotUtils.captureScreenshot(r.getName());
            } catch (Exception e) { log.error("Screenshot error: {}", e.getMessage()); }
        }
        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult r) {
        log.warn("--- SKIP: {}", r.getName());
        ExtentReportManager.logSkip("SKIPPED: " + r.getName());
        ExtentReportManager.removeTest();
    }
}
