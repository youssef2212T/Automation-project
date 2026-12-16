package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    private static final By INFO_BLOCK = By.xpath("//div[@class='product-information']");
    private static final By NAME = By.xpath("//div[@class='product-information']/h2");
    private static final By PRICE = By.xpath("//div[@class='product-information']//span/span");
    private static final By QUANTITY = By.id("quantity");
    private static final By ADD_TO_CART = By.cssSelector("button.btn.btn-default.cart");

    private static final By WRITE_REVIEW_HEADER = By.xpath("//a[normalize-space()='Write Your Review']");
    private static final By REVIEW_NAME = By.id("name");
    private static final By REVIEW_EMAIL = By.id("email");
    private static final By REVIEW_TEXT = By.id("review");
    private static final By REVIEW_SUBMIT = By.id("button-review");
    private static final By REVIEW_SUCCESS = By.xpath("//span[normalize-space()='Thank you for your review.']");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return actions.getText(NAME);
    }

    public String getProductPrice() {
        return actions.getText(PRICE);
    }

    public String getProductInformationText() {
        return actions.getText(INFO_BLOCK);
    }

    @Step("Set quantity to {quantity}")
    public ProductDetailsPage setQuantity(String quantity) {
        actions.type(QUANTITY, quantity);
        return this;
    }

    @Step("Click 'Add to cart'")
    public ProductDetailsPage addToCart() {
        actions.click(ADD_TO_CART);
        return this;
    }

    public boolean isWriteReviewSectionVisible() {
        return actions.isDisplayed(WRITE_REVIEW_HEADER);
    }

    @Step("Submit a review as {name}")
    public ProductDetailsPage submitReview(String name, String email, String review) {
        actions.type(REVIEW_NAME, name);
        actions.type(REVIEW_EMAIL, email);
        actions.type(REVIEW_TEXT, review);
        actions.click(REVIEW_SUBMIT);
        return this;
    }

    public boolean isReviewSuccessVisible() {
        return actions.isDisplayed(REVIEW_SUCCESS);
    }

    public String getReviewSuccessText() {
        return actions.getText(REVIEW_SUCCESS);
    }
}
