package stepdefinitions;

import context.TestContext;
import framework.config.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;

public class CommonSteps {

    private final TestContext ctx;

    public CommonSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @Given("I am on the home page")
    public void iAmOnTheHomePage() {
        HomePage home = new HomePage(ctx.driver()).open();
        Assert.assertTrue(home.isHomePageVisible(), "Home page is not visible");
    }

    @When("I open the Products page")
    public void iOpenTheProductsPage() {
        new HomePage(ctx.driver()).goToProductsPage();
    }

    @When("I open the cart page")
    public void iOpenTheCartPage() {
        new HomePage(ctx.driver()).goToCartPage();
    }

    @When("I go to the login page")
    public void iGoToTheLoginPage() {
        new HomePage(ctx.driver()).goToLoginPage();
    }

    @Then("I am back on the home page")
    public void iAmBackOnTheHomePage() {
        HomePage home = new HomePage(ctx.driver());
        Assert.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        Assert.assertEquals(home.getCurrentUrl(), ConfigReader.homeUrl(), "Did not return to the home page");
    }
}
