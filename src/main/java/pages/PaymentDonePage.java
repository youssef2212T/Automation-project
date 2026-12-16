package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentDonePage extends BasePage {

    private static final By SUCCESS_MESSAGE =
            By.xpath("//p[contains(text(),'Congratulations! Your order has been confirmed!')]");
    private static final By DOWNLOAD_INVOICE = By.xpath("//a[contains(@href,'download_invoice')]");
    private static final By CONTINUE_BUTTON = By.xpath("//a[normalize-space()='Continue']");

    public PaymentDonePage(WebDriver driver) {
        super(driver);
    }

    public String getSuccessMessage() {
        return actions.getText(SUCCESS_MESSAGE);
    }

    @Step("Click 'Download Invoice'")
    public PaymentDonePage downloadInvoice() {
        actions.click(DOWNLOAD_INVOICE);
        return this;
    }

    @Step("Click 'Continue'")
    public HomePage clickContinue() {
        actions.click(CONTINUE_BUTTON);
        return new HomePage(driver);
    }
}
