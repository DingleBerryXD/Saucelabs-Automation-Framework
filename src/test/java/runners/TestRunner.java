package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * TestRunner - Main Cucumber TestNG Runner.
 *
 * Run specific tags via Maven:
 *   mvn test -Dcucumber.filter.tags="@smoke"
 *   mvn test -Dcucumber.filter.tags="@regression"
 *   mvn test -Dcucumber.filter.tags="@e2e"
 *   mvn test -Dcucumber.filter.tags="@login"
 *   mvn test -Dcucumber.filter.tags="@checkout"
 *
 * Run specific browser:
 *   mvn test -Dbrowser=firefox
 */
@CucumberOptions(
        features  = "src/test/resources/features",
        glue      = {"stepDefinitions", "hooks"},
        tags      = "@regression",
        plugin    = {
                "pretty",
                "html:reports/cucumber-html-report/index.html",
                "json:reports/cucumber-json-report/cucumber.json",
                "junit:reports/cucumber-junit-report/cucumber.xml",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "rerun:reports/rerun.txt"
        },
        monochrome   = true,
        dryRun       = false,
        publish      = false
)
public class TestRunner extends AbstractTestNGCucumberTests {

    /**
     * Enable parallel scenario execution.
     * Controlled by testng.xml thread-count and parallel settings.
     */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
