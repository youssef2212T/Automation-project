package hooks;

import context.TestContext;
import framework.config.ConfigReader;
import framework.driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import models.User;
import org.openqa.selenium.WebDriver;
import utils.AllureHelper;
import utils.UserApiClient;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class Hooks {

    private final TestContext ctx;

    public Hooks(TestContext ctx) {
        this.ctx = ctx;
    }

    @BeforeAll
    public static void writeAllureEnvironment() {
        Properties env = new Properties();
        env.setProperty("Browser", ConfigReader.browser());
        env.setProperty("Headless", String.valueOf(ConfigReader.headless()));
        env.setProperty("Base.URL", ConfigReader.baseUrl());
        env.setProperty("OS", System.getProperty("os.name"));
        env.setProperty("Java", System.getProperty("java.version"));

        Path resultsDir = Paths.get(System.getProperty("allure.results.directory", "target/allure-results"));
        try {
            Files.createDirectories(resultsDir);
            try (OutputStream out = Files.newOutputStream(resultsDir.resolve("environment.properties"))) {
                env.store(out, "Allure environment");
            }
        } catch (IOException e) {
            System.err.println("Could not write Allure environment file: " + e.getMessage());
        }
    }

    @Before
    public void startBrowser() {
        ctx.setDriver(DriverFactory.createDriver());
    }

    @After
    public void closeBrowser(Scenario scenario) {
        WebDriver driver = ctx.driver();
        if (scenario.isFailed() && driver != null) {
            byte[] screenshot = AllureHelper.takeScreenshot(driver);
            if (screenshot != null) {
                scenario.attach(screenshot, "image/png", "Screenshot on failure");
            }
            try {
                scenario.attach(driver.getCurrentUrl(), "text/plain", "URL at failure");
            } catch (Exception ignored) {
            }
        }
        for (User user : ctx.usersToCleanUp()) {
            UserApiClient.deleteAccount(user);
        }
        ctx.usersToCleanUp().clear();
        DriverFactory.quitDriver();
    }
}
