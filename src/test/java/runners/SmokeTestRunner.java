package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * SmokeTestRunner - Runs only @smoke tagged scenarios for quick sanity checks.
 */
@CucumberOptions(
        features  = "src/test/resources/features",
        glue      = {"stepDefinitions", "hooks"},
        tags      = "@smoke",
        plugin    = {
                "pretty",
                "html:reports/smoke-html-report/index.html",
                "json:reports/smoke-json-report/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true
)
public class SmokeTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
