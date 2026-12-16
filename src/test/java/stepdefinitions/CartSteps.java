package stepdefinitions;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.Product;
import org.testng.Assert;
import pages.CartPage;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import utils.TestData;

public class CartSteps {

    private final TestContext ctx;

    public CartSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    @When("I add the {string} product to the cart")
    public void iAddTheProductToTheCart(String productKey) {
        new HomePage(ctx.driver()).addProductToCart(TestData.product(productKey).id());
    }

    @When("I continue shopping")
    public void iContinueShopping() {
        new HomePage(ctx.driver()).continueShopping();
    }

    @When("I view the cart from the popup")
    public void iViewTheCartFromThePopup() {
        new HomePage(ctx.driver()).viewCartFromModal();
    }

    @Then("the cart page is displayed")
    public void theCartPageIsDisplayed() {
        Assert.assertEquals(new CartPage(ctx.driver()).getBreadcrumbText(),
                TestData.message("shoppingCartBreadcrumb"), "Cart page breadcrumb");
    }

    @Then("the cart shows the {string} product with a single unit")
    public void theCartShowsTheProductWithASingleUnit(String productKey) {
        Product product = TestData.product(productKey);
        CartPage cart = new CartPage(ctx.driver());
        Assert.assertTrue(cart.isProductInCart(product.name()), product.name() + " is not in the cart");
        Assert.assertEquals(cart.getPrice(product.id()), product.price(), product.name() + " price");
        Assert.assertEquals(cart.getQuantity(product.id()), "1", product.name() + " quantity");
        Assert.assertEquals(cart.getTotal(product.id()), product.price(), product.name() + " total");
    }

    @When("I set the test data quantity and add the product to the cart")
    public void iSetTheTestDataQuantityAndAddTheProductToTheCart() {
        new ProductDetailsPage(ctx.driver()).setQuantity(TestData.bulkQuantity()).addToCart();
    }

    @Then("the cart shows the {string} product with the test data quantity")
    public void theCartShowsTheProductWithTheTestDataQuantity(String productKey) {
        Product product = TestData.product(productKey);
        CartPage cart = new CartPage(ctx.driver());
        Assert.assertTrue(cart.isProductInCart(product.name()), product.name() + " is not in the cart");
        Assert.assertEquals(cart.getQuantity(product.id()), TestData.bulkQuantity(), "Quantity in cart");
    }

    @When("I remove the {string} product from the cart")
    public void iRemoveTheProductFromTheCart(String productKey) {
        Product product = TestData.product(productKey);
        CartPage cart = new CartPage(ctx.driver());
        cart.removeProduct(product.id());
        cart.waitUntilProductRemoved(product.id());
    }

    @Then("the cart is empty")
    public void theCartIsEmpty() {
        Assert.assertEquals(new CartPage(ctx.driver()).getEmptyCartMessage(),
                TestData.message("cartEmpty"), "Empty cart message");
    }

    @When("I add the first search result to the cart")
    public void iAddTheFirstSearchResultToTheCart() {
        ctx.setAddedProductName(new ProductsPage(ctx.driver()).addFirstListedProductToCart());
    }

    @Then("the recommended items section is visible")
    public void theRecommendedItemsSectionIsVisible() {
        HomePage home = new HomePage(ctx.driver());
        Assert.assertTrue(home.isRecommendedItemsVisible(), "'Recommended items' is not visible");
        Assert.assertTrue(home.getRecommendedItemsTitle().equalsIgnoreCase(TestData.message("recommendedItemsTitle")),
                "Recommended items title was: " + home.getRecommendedItemsTitle());
    }

    @When("I add the first recommended item to the cart")
    public void iAddTheFirstRecommendedItemToTheCart() {
        ctx.setAddedProductName(new HomePage(ctx.driver()).addFirstRecommendedItemToCart());
    }

    @Then("the cart contains the added product")
    public void theCartContainsTheAddedProduct() {
        Assert.assertTrue(new CartPage(ctx.driver()).isProductInCart(ctx.addedProductName()),
                ctx.addedProductName() + " is not in the cart");
    }
}
