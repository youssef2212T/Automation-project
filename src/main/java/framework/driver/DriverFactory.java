package framework.driver;

import framework.config.ConfigReader;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        Path downloadDir = prepareDownloadDir();
        boolean headless = ConfigReader.headless();

        WebDriver driver = switch (ConfigReader.browser()) {
            case "firefox" -> createFirefox(headless, downloadDir);
            case "chrome" -> createChrome(headless, downloadDir);
            case "edge" -> createEdge(headless, downloadDir);
            default -> throw new IllegalArgumentException(
                    "Unsupported browser '" + ConfigReader.browser() + "'. Use firefox, chrome or edge.");
        };

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.pageLoadTimeoutSeconds()));
        if (headless) {
            driver.manage().window().setSize(new Dimension(1920, 1080));
        } else {
            driver.manage().window().maximize();
        }
        DRIVER.set(driver);
        return driver;
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }

    public static Path getDownloadDir() {
        return Paths.get(System.getProperty("user.dir"), "target", "downloads");
    }

    private static WebDriver createFirefox(boolean headless, Path downloadDir) {
        FirefoxOptions options = new FirefoxOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        if (headless) {
            options.addArguments("-headless");
        }
        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.dir", downloadDir.toString());
        options.addPreference("browser.download.useDownloadDir", true);
        options.addPreference("browser.helperApps.neverAsk.saveToDisk",
                "text/plain,application/octet-stream,application/pdf,text/csv");
        options.addPreference("pdfjs.disabled", true);

        FirefoxDriver driver = new FirefoxDriver(options);

        String extension = ConfigReader.adblockExtensionPath();
        if (!extension.isBlank()) {
            Path xpi = Paths.get(extension);
            if (Files.exists(xpi)) {
                driver.installExtension(xpi, true);
            } else {
                System.err.println("[DriverFactory] adblock.extension.path not found, continuing without it: " + xpi);
            }
        }
        return driver;
    }

    private static WebDriver createChrome(boolean headless, Path downloadDir) {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--disable-notifications", "--remote-allow-origins=*");
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        options.setExperimentalOption("prefs", downloadPrefs(downloadDir));
        return new ChromeDriver(options);
    }

    private static WebDriver createEdge(boolean headless, Path downloadDir) {
        EdgeOptions options = new EdgeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--disable-notifications", "--remote-allow-origins=*");
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        options.setExperimentalOption("prefs", downloadPrefs(downloadDir));
        return new EdgeDriver(options);
    }

    private static Map<String, Object> downloadPrefs(Path downloadDir) {
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir.toString());
        prefs.put("download.prompt_for_download", false);
        return prefs;
    }

    private static Path prepareDownloadDir() {
        Path dir = getDownloadDir();
        try {
            Files.createDirectories(dir);
            try (Stream<Path> files = Files.list(dir)) {
                files.filter(Files::isRegularFile).forEach(f -> f.toFile().delete());
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Could not prepare download directory " + dir, e);
        }
        return dir;
    }
}
