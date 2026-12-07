package ar.org.icaro.Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "ar.org.icaro.Steps",
                "ar.org.icaro.Runner"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html"
        },
        monochrome = true,
        tags = "@orangehrm-regression"
)
public class TestRunner extends AbstractTestNGCucumberTests {
        @Override
        @DataProvider(parallel = false)
        public Object[][] scenarios() {
                return super.scenarios();
        }
}