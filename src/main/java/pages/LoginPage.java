package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final By NEW_USER_SIGNUP_HEADER = By.xpath("//h2[text()='New User Signup!']");
    private static final By LOGIN_HEADER = By.xpath("//h2[text()='Login to your account']");

    private static final By SIGNUP_NAME = By.name("name");
    private static final By SIGNUP_EMAIL = By.cssSelector("input[data-qa='signup-email']");
    private static final By SIGNUP_BUTTON = By.cssSelector("button[data-qa='signup-button']");

    private static final By LOGIN_EMAIL = By.cssSelector("input[data-qa='login-email']");
    private static final By LOGIN_PASSWORD = By.cssSelector("input[data-qa='login-password']");
    private static final By LOGIN_BUTTON = By.cssSelector("button[data-qa='login-button']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isNewUserSignupHeaderVisible() {
        return actions.isDisplayed(NEW_USER_SIGNUP_HEADER);
    }

    public boolean isLoginHeaderVisible() {
        return actions.isDisplayed(LOGIN_HEADER);
    }

    @Step("Start signup with name {name} and email {email}")
    public SignupPage startSignup(String name, String email) {
        actions.type(SIGNUP_NAME, name);
        actions.type(SIGNUP_EMAIL, email);
        actions.click(SIGNUP_BUTTON);
        return new SignupPage(driver);
    }

    @Step("Try to sign up with name {name} and email {email}")
    public LoginPage startSignupExpectingError(String name, String email) {
        actions.type(SIGNUP_NAME, name);
        actions.type(SIGNUP_EMAIL, email);
        actions.click(SIGNUP_BUTTON);
        return this;
    }

    @Step("Log in as {email}")
    public HomePage login(String email, String password) {
        actions.type(LOGIN_EMAIL, email);
        actions.type(LOGIN_PASSWORD, password);
        actions.click(LOGIN_BUTTON);
        return new HomePage(driver);
    }

    @Step("Try to log in as {email}")
    public LoginPage loginExpectingError(String email, String password) {
        actions.type(LOGIN_EMAIL, email);
        actions.type(LOGIN_PASSWORD, password);
        actions.click(LOGIN_BUTTON);
        return this;
    }

    public boolean isErrorMessageVisible(String message) {
        return actions.isDisplayed(By.xpath("//p[normalize-space()='" + message + "']"));
    }
}
