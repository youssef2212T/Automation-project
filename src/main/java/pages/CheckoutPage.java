package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private static final By ADDRESS_DETAILS_HEADING =
            By.xpath("//h2[contains(@class, 'heading') and normalize-space()='Address Details']");
    private static final By REVIEW_ORDER_HEADING =
            By.xpath("//h2[contains(@class, 'heading') and normalize-space()='Review Your Order']");
    private static final By DELIVERY_ADDRESS = By.id("address_delivery");
    private static final By BILLING_ADDRESS = By.id("address_invoice");
    private static final By COMMENT_BOX = By.name("message");
    private static final By PLACE_ORDER = By.xpath("//a[@href='/payment']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public String getAddressDetailsHeading() {
        return actions.getText(ADDRESS_DETAILS_HEADING);
    }

    public boolean isReviewOrderVisible() {
        return actions.isDisplayed(REVIEW_ORDER_HEADING);
    }

    public String getDeliveryAddress() {
        return actions.getText(DELIVERY_ADDRESS);
    }

    public String getBillingAddress() {
        return actions.getText(BILLING_ADDRESS);
    }

    @Step("Enter order comment")
    public CheckoutPage enterComment(String comment) {
        actions.type(COMMENT_BOX, comment);
        return this;
    }

    @Step("Click 'Place Order'")
    public PaymentPage placeOrder() {
        actions.click(PLACE_ORDER);
        return new PaymentPage(driver);
    }
}
