package hooks;

import com.saucedemo.config.ConfigReader;
import com.saucedemo.drivers.DriverManager;
import com.saucedemo.utils.ExtentReportManager;
import com.saucedemo.utils.ScreenshotUtils;
import io.cucumber.java.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Hooks - Cucumber Before/After hooks for driver init, teardown, and reporting.
 */
public class Hooks {

    private static final Logger log = LogManager.getLogger(Hooks.class);
    private static final ConfigReader config = ConfigReader.getInstance();

    @Before
    public void setUp(Scenario scenario) {
        log.info("========================================");
        log.info("SCENARIO STARTED: {}", scenario.getName());
        log.info("Tags: {}", scenario.getSourceTagNames());
        log.info("========================================");

        DriverManager.initDriver();
        DriverManager.getDriver().get(config.getBaseUrl());
    }

    @After
    public void tearDown(Scenario scenario) {
        log.info("========================================");
        log.info("SCENARIO FINISHED: {} | Status: {}", scenario.getName(), scenario.getStatus());
        log.info("========================================");

        if (scenario.isFailed()) {
            log.error("Scenario FAILED: {}", scenario.getName());
            if (config.captureOnFailure()) {
                try {
                    byte[] screenshot = ScreenshotUtils.captureScreenshotAsBytes();
                    scenario.attach(screenshot, "image/png", scenario.getName() + "_failure");
                    log.info("Screenshot attached to failed scenario");
                } catch (Exception e) {
                    log.error("Could not attach screenshot: {}", e.getMessage());
                }
            }
        }

        DriverManager.quitDriver();
    }

    @BeforeStep
    public void beforeStep(Scenario scenario) {
        log.debug("Executing step in: {}", scenario.getName());
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                byte[] screenshot = ScreenshotUtils.captureScreenshotAsBytes();
                scenario.attach(screenshot, "image/png", "Step Failed");
            } catch (Exception e) {
                log.warn("Could not capture step failure screenshot: {}", e.getMessage());
            }
        }
    }
}
