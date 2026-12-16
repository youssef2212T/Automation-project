package stepdefinitions;

import context.TestContext;
import framework.driver.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.CartPage;
import pages.CheckoutPage;
import pages.PaymentDonePage;
import utils.FileUtils;
import utils.TestData;

import java.nio.file.Path;
import java.time.Duration;
import java.util.Optional;

public class CheckoutSteps {

    private final TestContext ctx;

    public CheckoutSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @When("I proceed to checkout")
    public void iProceedToCheckout() {
        new CartPage(ctx.driver()).proceedToCheckout();
    }

    @When("I proceed to checkout as a guest")
    public void iProceedToCheckoutAsAGuest() {
        new CartPage(ctx.driver()).proceedToCheckoutAsGuest();
    }

    @When("I choose register or login in the popup")
    public void iChooseRegisterOrLoginInThePopup() {
        new CartPage(ctx.driver()).clickRegisterLoginInModal();
    }

    @Then("the checkout page shows the address details and order review")
    public void theCheckoutPageShowsTheAddressDetailsAndOrderReview() {
        CheckoutPage checkout = new CheckoutPage(ctx.driver());
        Assert.assertEquals(checkout.getAddressDetailsHeading(), TestData.message("addressDetails"),
                "Checkout page heading");
        Assert.assertTrue(checkout.isReviewOrderVisible(), "'Review Your Order' is not visible");
    }

    @When("I place the order and pay with the test card")
    public void iPlaceTheOrderAndPayWithTheTestCard() {
        new CheckoutPage(ctx.driver())
                .enterComment(TestData.orderComment())
                .placeOrder()
                .payAndConfirm(TestData.paymentCard());
    }

    @Then("the order confirmation message is shown")
    public void theOrderConfirmationMessageIsShown() {
        Assert.assertEquals(new PaymentDonePage(ctx.driver()).getSuccessMessage(),
                TestData.message("orderConfirmed"), "Order confirmation message");
    }

    @Then("the delivery and billing addresses match the user registration details")
    public void theDeliveryAndBillingAddressesMatchTheUserRegistrationDetails() {
        CheckoutPage checkout = new CheckoutPage(ctx.driver());
        String delivery = checkout.getDeliveryAddress();
        String billing = checkout.getBillingAddress();
        for (String line : ctx.user().expectedAddressLines()) {
            Assert.assertTrue(delivery.contains(line), "Delivery address is missing: " + line + " | was: " + delivery);
            Assert.assertTrue(billing.contains(line), "Billing address is missing: " + line + " | was: " + billing);
        }
    }

    @When("I download the invoice")
    public void iDownloadTheInvoice() {
        new PaymentDonePage(ctx.driver()).downloadInvoice();
    }

    @Then("the invoice file is downloaded")
    public void theInvoiceFileIsDownloaded() {
        Optional<Path> invoice = FileUtils.waitForDownload(
                DriverFactory.getDownloadDir(), TestData.message("invoicePrefix"), Duration.ofSeconds(20));
        Assert.assertTrue(invoice.isPresent(),
                "Invoice file was not downloaded to " + DriverFactory.getDownloadDir());
    }

    @When("I click continue on the order page")
    public void iClickContinueOnTheOrderPage() {
        new PaymentDonePage(ctx.driver()).clickContinue();
    }
}
