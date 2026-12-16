package framework.actions;

import framework.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ElementActions {

    private static final String CLEAR_ADS_JS = """
            const selectors = [
              'iframe[id^="aswift"]', 'iframe[id^="google_ads"]',
              'iframe[src*="googlesyndication"]', 'iframe[src*="doubleclick"]',
              'ins.adsbygoogle', 'div[id^="google_ads"]', 'div#ad_position_box',
              'div.google-auto-placed', '#aswift_0_host', '#aswift_1_host', '#aswift_2_host'
            ];
            document.querySelectorAll(selectors.join(',')).forEach(e => e.remove());
            if (location.hash === '#google_vignette') {
              history.replaceState(null, '', location.pathname + location.search);
            }
            """;

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.explicitWaitSeconds()));
    }

    public void navigateTo(String url) {
        driver.get(url);
        clearAds();
    }

    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        int hash = url.indexOf('#');
        return hash >= 0 ? url.substring(0, hash) : url;
    }

    public void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    public WebElement waitForPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public WebElement waitForVisible(By locator) {
        clearAds();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitForInvisibility(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void click(By locator) {
        clearAds();
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            scrollIntoView(element);
            element.click();
        } catch (ElementNotInteractableException | StaleElementReferenceException e) {

            clearAds();
            jsClick(locator);
        }
    }

    public void jsClick(By locator) {
        WebElement element = waitForPresence(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        scrollIntoView(element);
        element.clear();
        element.sendKeys(text);
    }

    public void uploadFile(By locator, String absolutePath) {
        waitForPresence(locator).sendKeys(absolutePath);
    }

    public void selectByVisibleText(By locator, String text) {
        new Select(waitForVisible(locator)).selectByVisibleText(text);
    }

    public void selectByValue(By locator, String value) {
        new Select(waitForVisible(locator)).selectByValue(value);
    }

    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    public List<String> getTexts(By locator) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        return driver.findElements(locator).stream().map(e -> e.getText().trim()).toList();
    }

    public String getTextContent(By locator) {
        String text = waitForPresence(locator).getAttribute("textContent");
        return text == null ? "" : text.trim();
    }

    public String getAttribute(By locator, String attribute) {
        return waitForPresence(locator).getAttribute(attribute);
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    public long getScrollPosition() {
        Object y = ((JavascriptExecutor) driver).executeScript("return Math.round(window.pageYOffset);");
        return ((Number) y).longValue();
    }

    public void waitUntilScrolledToTop() {
        wait.until(d -> getScrollPosition() <= 5);
    }

    public void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    public void clearAds() {
        try {
            ((JavascriptExecutor) driver).executeScript(CLEAR_ADS_JS);
        } catch (WebDriverException ignored) {

        }
    }
}
