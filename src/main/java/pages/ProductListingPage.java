package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public abstract class ProductListingPage extends BasePage {

    private static final By FEATURES_TITLE =
            By.xpath("//div[@class='features_items']/h2[@class='title text-center']");
    private static final By LISTED_PRODUCT_NAMES =
            By.xpath("//div[@class='features_items']//div[@class='productinfo text-center']/p");
    private static final By FIRST_LISTED_PRODUCT_NAME =
            By.xpath("(//div[@class='features_items']//div[@class='productinfo text-center']/p)[1]");
    private static final By FIRST_LISTED_ADD_TO_CART =
            By.xpath("(//div[@class='features_items']//a[contains(@class,'add-to-cart')])[1]");

    protected ProductListingPage(WebDriver driver) {
        super(driver);
    }

    public String getListingTitle() {
        return actions.getText(FEATURES_TITLE);
    }

    public List<String> getListedProductNames() {
        return actions.getTexts(LISTED_PRODUCT_NAMES);
    }

    @Step("Open the details page of product number {position} in the list")
    public ProductDetailsPage viewProduct(int position) {
        actions.click(By.xpath("(//a[contains(@href, '/product_details/')])[" + position + "]"));
        return new ProductDetailsPage(driver);
    }

    @Step("Add product with id {productId} to the cart")
    public void addProductToCart(int productId) {
        actions.jsClick(By.xpath("(//a[@data-product-id='" + productId + "'])[1]"));
    }

    @Step("Add the first listed product to the cart")
    public String addFirstListedProductToCart() {
        String name = actions.getTextContent(FIRST_LISTED_PRODUCT_NAME);
        actions.jsClick(FIRST_LISTED_ADD_TO_CART);
        return name;
    }
}
