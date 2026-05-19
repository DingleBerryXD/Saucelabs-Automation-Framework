package com.saucedemo.listeners;

import com.saucedemo.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private static final Logger log = LogManager.getLogger(RetryAnalyzer.class);
    private int count = 0;
    private final int max = ConfigReader.getInstance().getMaxRetryCount();

    @Override
    public boolean retry(ITestResult result) {
        if (!result.isSuccess() && count < max) {
            count++;
            log.warn("Retrying '{}' [{}/{}]", result.getName(), count, max);
            return true;
        }
        return false;
    }
}
