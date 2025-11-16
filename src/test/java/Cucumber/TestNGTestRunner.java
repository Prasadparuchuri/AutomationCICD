package Cucumber;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
// ❗ Ensure this path matches where your .feature actually is.
// If your features are in src/test/resources/features use that path.
        features = "src/test/java/Cucumber",
        glue = "StepDefinitions",
        monochrome = true,
        tags="@Regression",
        plugin = {"pretty","json:target/cucumber.json"}
)
public class TestNGTestRunner extends AbstractTestNGCucumberTests {
}