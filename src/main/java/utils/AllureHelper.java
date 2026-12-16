package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

public final class AllureHelper {

    private AllureHelper() {
    }

    public static byte[] takeScreenshot(WebDriver driver) {
        if (driver instanceof TakesScreenshot screenshotter) {
            try {
                return screenshotter.getScreenshotAs(OutputType.BYTES);
            } catch (WebDriverException ignored) {
                return null;
            }
        }
        return null;
    }
}
