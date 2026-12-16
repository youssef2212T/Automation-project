package stepdefinitions;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;
import utils.TestData;

public class FooterSteps {

    private final TestContext ctx;

    public FooterSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @When("I scroll down to the footer")
    public void iScrollDownToTheFooter() {
        new HomePage(ctx.driver()).scrollToBottom();
    }

    @Then("the subscription section is visible")
    public void theSubscriptionSectionIsVisible() {
        Assert.assertTrue(new HomePage(ctx.driver()).isSubscriptionSectionVisible(),
                "'Subscription' section is not visible");
    }

    @When("I subscribe with the test data email")
    public void iSubscribeWithTheTestDataEmail() {
        new HomePage(ctx.driver()).subscribe(TestData.subscriptionEmail());
    }

    @Then("the subscription success message is shown")
    public void theSubscriptionSuccessMessageIsShown() {
        HomePage page = new HomePage(ctx.driver());
        Assert.assertTrue(page.isSubscriptionSuccessVisible(), "Subscription success message is not visible");
        Assert.assertTrue(page.getSubscriptionSuccessText().toLowerCase()
                        .contains(TestData.message("subscriptionSuccess").toLowerCase()),
                "Subscription success text was: " + page.getSubscriptionSuccessText());
    }

    @When("I click the scroll up arrow")
    public void iClickTheScrollUpArrow() {
        new HomePage(ctx.driver()).clickScrollUpArrow();
    }

    @When("I scroll up without the arrow button")
    public void iScrollUpWithoutTheArrowButton() {
        new HomePage(ctx.driver()).scrollToTop();
    }

    @Then("the page is back at the top with the slider headline visible")
    public void thePageIsBackAtTheTop() {
        HomePage home = new HomePage(ctx.driver());
        home.waitUntilScrolledToTop();
        Assert.assertTrue(home.getScrollPosition() <= 5, "Page did not scroll back to the top");
        Assert.assertTrue(home.isSliderDisplayed(), "Slider is not visible at the top of the page");
        Assert.assertTrue(home.isSliderHeadlinePresent(), "Slider headline text is missing");
    }
}
