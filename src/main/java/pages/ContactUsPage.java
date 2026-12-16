package pages;

import io.qameta.allure.Step;
import models.ContactMessage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.FileUtils;

public class ContactUsPage extends BasePage {

    private static final By GET_IN_TOUCH = By.xpath("//h2[normalize-space()='Get In Touch']");
    private static final By NAME = By.cssSelector("input[data-qa='name']");
    private static final By EMAIL = By.cssSelector("input[data-qa='email']");
    private static final By SUBJECT = By.cssSelector("input[data-qa='subject']");
    private static final By MESSAGE = By.cssSelector("textarea[data-qa='message']");
    private static final By UPLOAD = By.name("upload_file");
    private static final By SUBMIT = By.cssSelector("input[data-qa='submit-button']");
    private static final By SUCCESS = By.xpath("//div[@class='status alert alert-success']");
    private static final By HOME_BUTTON = By.cssSelector("#form-section a.btn.btn-success");

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isGetInTouchVisible() {
        return actions.isDisplayed(GET_IN_TOUCH);
    }

    @Step("Fill in the contact form and submit")
    public ContactUsPage submitForm(ContactMessage form) {
        actions.type(NAME, form.name());
        actions.type(EMAIL, form.email());
        actions.type(SUBJECT, form.subject());
        actions.type(MESSAGE, form.message());
        actions.uploadFile(UPLOAD, FileUtils.resourceAbsolutePath(form.attachment()));
        actions.click(SUBMIT);
        actions.acceptAlert();
        return this;
    }

    public boolean isSuccessMessageVisible() {
        return actions.isDisplayed(SUCCESS);
    }

    public String getSuccessMessage() {
        return actions.getText(SUCCESS);
    }

    @Step("Click 'Home'")
    public HomePage clickHome() {
        actions.click(HOME_BUTTON);
        return new HomePage(driver);
    }
}
