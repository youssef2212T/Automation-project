package stepdefinitions;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.Category;
import models.Product;
import models.Review;
import org.testng.Assert;
import pages.BasePage;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import utils.TestData;

import java.util.List;

public class ProductSteps {

    private final TestContext ctx;

    public ProductSteps(TestContext ctx) {
        this.ctx = ctx;
    }

    private static void assertEqualsIgnoreCase(String actual, String expected, String message) {
        Assert.assertTrue(actual.equalsIgnoreCase(expected),
                message + " | expected: [" + expected + "] but was: [" + actual + "]");
    }

    @Then("the all products list is visible")
    public void theAllProductsListIsVisible() {
        assertEqualsIgnoreCase(new ProductsPage(ctx.driver()).getListingTitle(),
                TestData.message("allProductsTitle"), "Products page title");
    }

    @When("I open the first product details")
    public void iOpenTheFirstProductDetails() {
        new HomePage(ctx.driver()).viewProduct(1).waitForUrlContains("/product_details/");
    }

    @Then("the details of the {string} product are displayed")
    public void theDetailsOfTheProductAreDisplayed(String productKey) {
        Product product = TestData.product(productKey);
        ProductDetailsPage details = new ProductDetailsPage(ctx.driver());
        details.waitForUrlContains("/product_details/" + product.id());

        Assert.assertEquals(details.getProductName(), product.name(), "Product name");
        Assert.assertEquals(details.getProductPrice(), product.price(), "Product price");

        String information = details.getProductInformationText();
        for (String label : TestData.productDetailLabels()) {
            Assert.assertTrue(information.contains(label), "Product detail is missing: " + label);
        }
    }

    @When("I search for the test data search term")
    public void iSearchForTheTestDataSearchTerm() {
        new ProductsPage(ctx.driver()).searchFor(TestData.searchTerm());
    }

    @Then("the searched products section is visible")
    public void theSearchedProductsSectionIsVisible() {
        Assert.assertTrue(new ProductsPage(ctx.driver()).isSearchedProductsTitleVisible(),
                "'Searched Products' is not visible");
    }

    @Then("the search results contain the searched product")
    public void theSearchResultsContainTheSearchedProduct() {
        String term = TestData.searchTerm();
        List<String> names = new ProductsPage(ctx.driver()).getListedProductNames();
        Assert.assertFalse(names.isEmpty(), "Search returned no products");
        Assert.assertTrue(names.stream().anyMatch(n -> n.toLowerCase().contains(term.toLowerCase())),
                "No search result matches '" + term + "'. Results: " + names);
    }

    @Then("the category sidebar is visible")
    public void theCategorySidebarIsVisible() {
        assertEqualsIgnoreCase(new HomePage(ctx.driver()).getCategoryHeaderText(),
                TestData.message("categoryHeader"), "Category sidebar header");
    }

    @Then("every category from the test data opens with the expected title")
    public void everyCategoryFromTheTestDataOpensWithTheExpectedTitle() {
        BasePage current = new HomePage(ctx.driver());
        for (Category category : TestData.categories()) {
            ProductsPage page = current.openCategory(category.parent(), category.subCategoryId());
            assertEqualsIgnoreCase(page.getListingTitle(), category.expectedTitle(),
                    "Title of category " + category.parent() + "/" + category.subCategoryId());
            current = page;
        }
    }

    @Then("the brands sidebar is visible")
    public void theBrandsSidebarIsVisible() {
        Assert.assertTrue(new ProductsPage(ctx.driver()).isBrandsSectionVisible(), "Brands sidebar is not visible");
    }

    @Then("every brand from the test data opens its products page")
    public void everyBrandFromTheTestDataOpensItsProductsPage() {
        BasePage current = new ProductsPage(ctx.driver());
        for (String brand : TestData.brands()) {
            ProductsPage page = current.openBrand(brand);
            Assert.assertTrue(page.getListingTitle().toLowerCase().contains(brand.toLowerCase()),
                    "Brand page title does not contain " + brand + " | was: " + page.getListingTitle());
            Assert.assertFalse(page.getListedProductNames().isEmpty(), "No products listed for brand " + brand);
            current = page;
        }
    }

    @Then("the write your review section is visible")
    public void theWriteYourReviewSectionIsVisible() {
        Assert.assertTrue(new ProductDetailsPage(ctx.driver()).isWriteReviewSectionVisible(),
                "'Write Your Review' is not visible");
    }

    @When("I submit the review from the test data")
    public void iSubmitTheReviewFromTheTestData() {
        Review review = TestData.review();
        new ProductDetailsPage(ctx.driver()).submitReview(review.name(), review.email(), review.text());
    }

    @Then("the review thank you message is shown")
    public void theReviewThankYouMessageIsShown() {
        ProductDetailsPage details = new ProductDetailsPage(ctx.driver());
        Assert.assertTrue(details.isReviewSuccessVisible(), "Review success message is not visible");
        Assert.assertEquals(details.getReviewSuccessText(), TestData.message("reviewThanks"), "Review success text");
    }
}
