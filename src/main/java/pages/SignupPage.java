package pages;

import io.qameta.allure.Step;
import models.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage extends BasePage {

    private static final By ACCOUNT_INFO_HEADER = By.xpath("//b[normalize-space()='Enter Account Information']");
    private static final By ADDRESS_INFO_HEADER = By.xpath("//b[normalize-space()='Address Information']");

    private static final By GENDER_MR = By.id("id_gender1");
    private static final By GENDER_MRS = By.id("id_gender2");
    private static final By PASSWORD = By.id("password");
    private static final By DAYS = By.id("days");
    private static final By MONTHS = By.id("months");
    private static final By YEARS = By.id("years");
    private static final By NEWSLETTER = By.id("newsletter");
    private static final By SPECIAL_OFFERS = By.id("optin");

    private static final By FIRST_NAME = By.id("first_name");
    private static final By LAST_NAME = By.id("last_name");
    private static final By COMPANY = By.id("company");
    private static final By ADDRESS1 = By.id("address1");
    private static final By ADDRESS2 = By.id("address2");
    private static final By COUNTRY = By.id("country");
    private static final By STATE = By.id("state");
    private static final By CITY = By.id("city");
    private static final By ZIPCODE = By.id("zipcode");
    private static final By MOBILE = By.id("mobile_number");
    private static final By CREATE_ACCOUNT_BUTTON = By.cssSelector("button[data-qa='create-account']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountInformationVisible() {
        return actions.isDisplayed(ACCOUNT_INFO_HEADER);
    }

    public boolean isAddressInformationVisible() {
        return actions.isDisplayed(ADDRESS_INFO_HEADER);
    }

    @Step("Fill in account information")
    public SignupPage fillAccountInformation(User user) {
        actions.click("Mrs".equalsIgnoreCase(user.title()) ? GENDER_MRS : GENDER_MR);
        actions.type(PASSWORD, user.password());
        actions.selectByValue(DAYS, user.birthDay());
        actions.selectByVisibleText(MONTHS, user.birthMonth());
        actions.selectByValue(YEARS, user.birthYear());
        actions.click(NEWSLETTER);
        actions.click(SPECIAL_OFFERS);
        return this;
    }

    @Step("Fill in address information")
    public SignupPage fillAddressInformation(User user) {
        actions.type(FIRST_NAME, user.firstName());
        actions.type(LAST_NAME, user.lastName());
        actions.type(COMPANY, user.company());
        actions.type(ADDRESS1, user.address1());
        actions.type(ADDRESS2, user.address2());
        actions.selectByVisibleText(COUNTRY, user.country());
        actions.type(STATE, user.state());
        actions.type(CITY, user.city());
        actions.type(ZIPCODE, user.zipcode());
        actions.type(MOBILE, user.mobileNumber());
        return this;
    }

    @Step("Click 'Create Account'")
    public AccountResultPage createAccount() {
        actions.click(CREATE_ACCOUNT_BUTTON);
        return new AccountResultPage(driver);
    }
}
