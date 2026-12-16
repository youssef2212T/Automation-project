package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "classpath:features/subscription_scroll.feature",
        glue = {"stepdefinitions", "hooks"},
        plugin = {"pretty", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
        monochrome = true)
public class SubscriptionAndScrollRunner extends AbstractTestNGCucumberTests {
}
