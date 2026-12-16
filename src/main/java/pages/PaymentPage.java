package pages;

import io.qameta.allure.Step;
import models.PaymentCard;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage extends BasePage {

    private static final By NAME_ON_CARD = By.name("name_on_card");
    private static final By CARD_NUMBER = By.name("card_number");
    private static final By CVC = By.name("cvc");
    private static final By EXPIRY_MONTH = By.name("expiry_month");
    private static final By EXPIRY_YEAR = By.name("expiry_year");
    private static final By PAY_BUTTON = By.id("submit");

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    @Step("Enter payment details and confirm the order")
    public PaymentDonePage payAndConfirm(PaymentCard card) {
        actions.type(NAME_ON_CARD, card.nameOnCard());
        actions.type(CARD_NUMBER, card.cardNumber());
        actions.type(CVC, card.cvc());
        actions.type(EXPIRY_MONTH, card.expiryMonth());
        actions.type(EXPIRY_YEAR, card.expiryYear());
        actions.click(PAY_BUTTON);
        return new PaymentDonePage(driver);
    }
}
