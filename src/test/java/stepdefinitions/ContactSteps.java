package stepdefinitions;

import context.TestContext;
import framework.config.ConfigReader;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.ContactUsPage;
import pages.HomePage;
import pages.TestCasesPage;
import utils.TestData;

public class ContactSteps {

    private final TestContext ctx;

    public ContactSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @When("I open the Contact Us page")
    public void iOpenTheContactUsPage() {
        new HomePage(ctx.driver()).goToContactUsPage();
    }

    @Then("the get in touch header is visible")
    public void theGetInTouchHeaderIsVisible() {
        Assert.assertTrue(new ContactUsPage(ctx.driver()).isGetInTouchVisible(), "'Get In Touch' is not visible");
    }

    @When("I submit the contact form with the test data and an attachment")
    public void iSubmitTheContactForm() {
        new ContactUsPage(ctx.driver()).submitForm(TestData.contactMessage());
    }

    @Then("the contact success message is shown")
    public void theContactSuccessMessageIsShown() {
        ContactUsPage contact = new ContactUsPage(ctx.driver());
        Assert.assertTrue(contact.isSuccessMessageVisible(), "Success message is not visible");
        Assert.assertTrue(contact.getSuccessMessage().toLowerCase()
                        .contains(TestData.message("contactSuccess").toLowerCase()),
                "Contact success message text was: " + contact.getSuccessMessage());
    }

    @When("I click the Home button on the contact page")
    public void iClickTheHomeButtonOnTheContactPage() {
        new ContactUsPage(ctx.driver()).clickHome();
    }

    @When("I open the Test Cases page")
    public void iOpenTheTestCasesPage() {
        new HomePage(ctx.driver()).goToTestCasesPage();
    }

    @Then("the Test Cases page is displayed")
    public void theTestCasesPageIsDisplayed() {
        TestCasesPage testCases = new TestCasesPage(ctx.driver());
        testCases.waitForUrlContains(TestData.message("testCasesPath"));
        Assert.assertEquals(testCases.getCurrentUrl(),
                ConfigReader.baseUrl() + TestData.message("testCasesPath"), "Test Cases page was not reached");
    }
}
