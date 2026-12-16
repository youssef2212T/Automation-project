package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends ProductListingPage {

    private static final By SEARCH_INPUT = By.id("search_product");
    private static final By SEARCH_BUTTON = By.id("submit_search");
    private static final By SEARCHED_PRODUCTS_TITLE = By.xpath("//h2[normalize-space()='Searched Products']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Search for product '{term}'")
    public ProductsPage searchFor(String term) {
        actions.type(SEARCH_INPUT, term);
        actions.click(SEARCH_BUTTON);
        return this;
    }

    public boolean isSearchedProductsTitleVisible() {
        return actions.isDisplayed(SEARCHED_PRODUCTS_TITLE);
    }
}
