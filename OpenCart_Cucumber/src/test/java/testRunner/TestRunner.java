package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features", // Path to feature files
    glue = {"stepDefinitions", "hooks"},      // Path to step definitions
    plugin = {
        "pretty","html:reports/myreport.html",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    }, 
    monochrome = true,   // Makes console output readable
    dryRun = false,      // Mapping between scenario steps and step definition methods
    publish = true       // To publish report in cucumber server
    //tags = "@SmokeTest" // Runs scenarios with specific tags
)
public class TestRunner {
}