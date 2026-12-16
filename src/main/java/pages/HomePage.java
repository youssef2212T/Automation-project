package pages;

import framework.config.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends ProductListingPage {

    private static final By SLIDER = By.id("slider");
    private static final By SLIDER_HEADLINE =
            By.xpath("//h2[contains(.,'Full-Fledged practice website')]");
    private static final By RECOMMENDED_TITLE = By.xpath("//h2[normalize-space()='recommended items']");

    private static final String RECOMMENDED_SECTION = "//div[contains(@class,'recommended_items')]";
    private static final By FIRST_ACTIVE_RECOMMENDED_ADD = By.xpath(
            "(" + RECOMMENDED_SECTION + "//div[contains(@class,'item') and contains(@class,'active')]"
                    + "//a[contains(@class,'add-to-cart')])[1]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Open the home page")
    public HomePage open() {
        actions.navigateTo(ConfigReader.homeUrl());
        return this;
    }

    public boolean isHomePageVisible() {
        return actions.isDisplayed(SLIDER);
    }

    public boolean isSliderHeadlinePresent() {
        return actions.getTextContent(SLIDER_HEADLINE).contains("Full-Fledged practice website");
    }

    public boolean isSliderDisplayed() {
        return actions.isDisplayed(SLIDER);
    }

    public boolean isRecommendedItemsVisible() {
        return actions.isDisplayed(RECOMMENDED_TITLE);
    }

    public String getRecommendedItemsTitle() {
        return actions.getText(RECOMMENDED_TITLE);
    }

    @Step("Add the first recommended item to the cart")
    public String addFirstRecommendedItemToCart() {
        String productId = actions.getAttribute(FIRST_ACTIVE_RECOMMENDED_ADD, "data-product-id");
        By name = By.xpath("(" + RECOMMENDED_SECTION + "//a[@data-product-id='" + productId
                + "']/preceding-sibling::p)[1]");
        By add = By.xpath("(" + RECOMMENDED_SECTION + "//a[@data-product-id='" + productId + "'])[1]");
        String productName = actions.getTextContent(name);
        actions.jsClick(add);
        return productName;
    }
}
