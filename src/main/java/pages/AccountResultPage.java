package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountResultPage extends BasePage {

    private static final By ACCOUNT_CREATED = By.xpath("//b[normalize-space()='Account Created!']");
    private static final By ACCOUNT_DELETED = By.xpath("//b[normalize-space()='Account Deleted!']");
    private static final By CONTINUE_BUTTON = By.cssSelector("a[data-qa='continue-button']");

    public AccountResultPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountCreatedVisible() {
        return actions.isDisplayed(ACCOUNT_CREATED);
    }

    public boolean isAccountDeletedVisible() {
        return actions.isDisplayed(ACCOUNT_DELETED);
    }

    @Step("Click 'Continue'")
    public HomePage clickContinue() {
        actions.click(CONTINUE_BUTTON);
        return new HomePage(driver);
    }
}
