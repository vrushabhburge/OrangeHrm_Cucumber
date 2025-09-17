package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {
        "C:\\Users\\vrush\\Documents\\workspace-spring-tools-for-eclipse-4.31.0.RELEASE\\Cucumber_OrangeHRM\\Features\\LoginDemo.feature",
        "C:\\Users\\vrush\\Documents\\workspace-spring-tools-for-eclipse-4.31.0.RELEASE\\Cucumber_OrangeHRM\\Features\\support.feature"
    },
    glue = "stepDefinition",
    plugin = {"pretty", "html:target/cucumber-reports.html"},
    monochrome = true,
    publish = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
