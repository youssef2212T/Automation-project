package flows;

import models.User;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.AccountResultPage;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;

public final class UserFlows {

    private UserFlows() {
    }

    public static HomePage register(LoginPage login, User user) {
        Assert.assertTrue(login.isNewUserSignupHeaderVisible(), "'New User Signup!' is not visible");

        SignupPage signup = login.startSignup(user.name(), user.email());
        Assert.assertTrue(signup.isAccountInformationVisible(), "'Enter Account Information' is not visible");
        signup.fillAccountInformation(user);

        Assert.assertTrue(signup.isAddressInformationVisible(), "'Address Information' is not visible");
        signup.fillAddressInformation(user);

        AccountResultPage created = signup.createAccount();
        Assert.assertTrue(created.isAccountCreatedVisible(), "'Account Created!' is not visible");

        HomePage loggedIn = created.clickContinue();
        Assert.assertEquals(loggedIn.getLoggedInText(), user.loggedInText(), "User is not logged in after registering");
        return loggedIn;
    }

    public static void registerThroughUiAndLogOut(WebDriver driver, User user) {
        register(new HomePage(driver).open().goToLoginPage(), user).logout();
    }
}
