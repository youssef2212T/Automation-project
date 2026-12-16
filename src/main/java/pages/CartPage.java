package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private static final By BREADCRUMB = By.xpath("//ol[@class='breadcrumb']/li[@class='active']");
    private static final By PROCEED_TO_CHECKOUT = By.xpath("//a[contains(@class, 'check_out')]");
    private static final By REGISTER_LOGIN_IN_MODAL =
            By.xpath("//div[contains(@class, 'modal-content')]//a[@href='/login']");
    private static final By EMPTY_CART_MESSAGE = By.xpath("//span[@id='empty_cart']//b");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getBreadcrumbText() {
        return actions.getText(BREADCRUMB);
    }

    public boolean isProductInCart(String productName) {
        return actions.isDisplayed(
                By.xpath("//td[@class='cart_description']//a[normalize-space()='" + productName + "']"));
    }

    public String getPrice(int productId) {
        return actions.getText(By.xpath("//tr[@id='product-" + productId + "']//td[@class='cart_price']/p"));
    }

    public String getQuantity(int productId) {
        return actions.getText(By.xpath("//tr[@id='product-" + productId + "']//button[@class='disabled']"));
    }

    public String getTotal(int productId) {
        return actions.getText(By.xpath("//tr[@id='product-" + productId + "']//p[@class='cart_total_price']"));
    }

    @Step("Remove product {productId} from the cart")
    public CartPage removeProduct(int productId) {
        actions.click(By.xpath("//tr[@id='product-" + productId + "']//a[@class='cart_quantity_delete']"));
        return this;
    }

    public void waitUntilProductRemoved(int productId) {
        actions.waitForInvisibility(By.id("product-" + productId));
    }

    public String getEmptyCartMessage() {
        return actions.getText(EMPTY_CART_MESSAGE);
    }

    @Step("Click 'Proceed To Checkout'")
    public CheckoutPage proceedToCheckout() {
        actions.click(PROCEED_TO_CHECKOUT);
        return new CheckoutPage(driver);
    }

    @Step("Click 'Proceed To Checkout' as a guest")
    public CartPage proceedToCheckoutAsGuest() {
        actions.click(PROCEED_TO_CHECKOUT);
        return this;
    }

    @Step("Click 'Register / Login' in the checkout modal")
    public LoginPage clickRegisterLoginInModal() {
        actions.click(REGISTER_LOGIN_IN_MODAL);
        return new LoginPage(driver);
    }
}
