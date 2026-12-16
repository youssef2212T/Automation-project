package stepdefinitions;

import context.TestContext;
import flows.UserFlows;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import models.Credentials;
import models.User;
import org.testng.Assert;
import pages.AccountResultPage;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;
import utils.TestData;
import utils.UserApiClient;

public class AuthenticationSteps {

    private final TestContext ctx;

    public AuthenticationSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @Given("a new user with unique details")
    public void aNewUserWithUniqueDetails() {
        User user = TestData.newUser();
        ctx.setUser(user);
        ctx.trackForCleanup(user);
    }

    @Given("a registered user exists")
    public void aRegisteredUserExists() {
        User user = TestData.newUser();
        ctx.setUser(user);
        ctx.trackForCleanup(user);

        boolean createdViaApi = UserApiClient.createAccount(user) && UserApiClient.verifyLogin(user);
        if (createdViaApi) {
            Allure.step("Precondition: user " + user.email() + " created through the REST API");
        } else {
            Allure.step("Precondition: REST API unavailable, creating user " + user.email() + " through the UI");
            UserFlows.registerThroughUiAndLogOut(ctx.driver(), user);
        }
    }

    @Then("the new user signup section is visible")
    public void theNewUserSignupSectionIsVisible() {
        Assert.assertTrue(new LoginPage(ctx.driver()).isNewUserSignupHeaderVisible(),
                "'New User Signup!' is not visible");
    }

    @Then("the login form is visible")
    public void theLoginFormIsVisible() {
        Assert.assertTrue(new LoginPage(ctx.driver()).isLoginHeaderVisible(),
                "'Login to your account' is not visible");
    }

    @When("I start the signup with the user name and email")
    public void iStartTheSignup() {
        new LoginPage(ctx.driver()).startSignup(ctx.user().name(), ctx.user().email());
    }

    @Then("the account information form is visible")
    public void theAccountInformationFormIsVisible() {
        Assert.assertTrue(new SignupPage(ctx.driver()).isAccountInformationVisible(),
                "'Enter Account Information' is not visible");
    }

    @When("I fill in the account information")
    public void iFillInTheAccountInformation() {
        new SignupPage(ctx.driver()).fillAccountInformation(ctx.user());
    }

    @Then("the address information form is visible")
    public void theAddressInformationFormIsVisible() {
        Assert.assertTrue(new SignupPage(ctx.driver()).isAddressInformationVisible(),
                "'Address Information' is not visible");
    }

    @When("I fill in the address information and create the account")
    public void iFillInTheAddressInformationAndCreateTheAccount() {
        new SignupPage(ctx.driver()).fillAddressInformation(ctx.user()).createAccount();
    }

    @Then("the account created message is shown")
    public void theAccountCreatedMessageIsShown() {
        Assert.assertTrue(new AccountResultPage(ctx.driver()).isAccountCreatedVisible(),
                "'Account Created!' is not visible");
    }

    @When("I click continue on the account page")
    public void iClickContinueOnTheAccountPage() {
        new AccountResultPage(ctx.driver()).clickContinue();
    }

    @When("I register the user through the signup form")
    public void iRegisterTheUserThroughTheSignupForm() {
        UserFlows.register(new LoginPage(ctx.driver()), ctx.user());
    }

    @Then("I am logged in as the user")
    public void iAmLoggedInAsTheUser() {
        Assert.assertEquals(new HomePage(ctx.driver()).getLoggedInText(), ctx.user().loggedInText(),
                "User is not logged in");
    }

    @When("I delete the account")
    public void iDeleteTheAccount() {
        new HomePage(ctx.driver()).deleteAccount();
    }

    @Then("the account deleted message is shown")
    public void theAccountDeletedMessageIsShown() {
        Assert.assertTrue(new AccountResultPage(ctx.driver()).isAccountDeletedVisible(),
                "'Account Deleted!' is not visible");
    }

    @When("I log in with the user credentials")
    public void iLogInWithTheUserCredentials() {
        new LoginPage(ctx.driver()).login(ctx.user().email(), ctx.user().password());
    }

    @When("I log in with invalid credentials")
    public void iLogInWithInvalidCredentials() {
        Credentials invalid = TestData.invalidCredentials();
        new LoginPage(ctx.driver()).loginExpectingError(invalid.email(), invalid.password());
    }

    @Then("an invalid login error message is shown")
    public void anInvalidLoginErrorMessageIsShown() {
        Assert.assertTrue(new LoginPage(ctx.driver()).isErrorMessageVisible(TestData.message("invalidLogin")),
                "Invalid-login error message is not visible");
    }

    @When("I log out")
    public void iLogOut() {
        new HomePage(ctx.driver()).logout();
    }

    @Then("I am on the login page")
    public void iAmOnTheLoginPage() {
        LoginPage login = new LoginPage(ctx.driver());
        login.waitForUrlContains("/login");
        Assert.assertTrue(login.getCurrentUrl().contains("/login"), "User was not redirected to the login page");
        Assert.assertTrue(login.isLoginHeaderVisible(), "Login page is not displayed after logout");
    }

    @When("I try to sign up with the user name and email")
    public void iTryToSignUpWithTheUserNameAndEmail() {
        new LoginPage(ctx.driver()).startSignupExpectingError(ctx.user().name(), ctx.user().email());
    }

    @Then("an email already exists error message is shown")
    public void anEmailAlreadyExistsErrorMessageIsShown() {
        Assert.assertTrue(new LoginPage(ctx.driver()).isErrorMessageVisible(TestData.message("existingEmail")),
                "'Email Address already exist!' is not visible");
    }
}
