package pages;

import framework.actions.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {

    private static final By LOGIN_LINK = By.xpath("//a[contains(@href, '/login')]");
    private static final By PRODUCTS_LINK = By.cssSelector("a[href='/products']");
    private static final By CART_LINK = By.cssSelector("a[href='/view_cart']");
    private static final By CONTACT_US_LINK = By.xpath("//a[contains(@href, '/contact_us')]");
    private static final By TEST_CASES_LINK = By.xpath("//a[normalize-space()='Test Cases']");
    private static final By LOGOUT_LINK = By.xpath("//a[contains(@href, '/logout')]");
    private static final By DELETE_ACCOUNT_LINK = By.cssSelector("a[href='/delete_account']");
    private static final By LOGGED_IN_AS = By.xpath("//i[contains(@class, 'fa-user')]/parent::a");

    private static final By SUBSCRIPTION_TITLE = By.xpath("//h2[normalize-space()='Subscription']");
    private static final By SUBSCRIPTION_INPUT = By.xpath("//input[@placeholder='Your email address']");
    private static final By SUBSCRIBE_BUTTON = By.xpath("//button[@id='subscribe']");
    private static final By SUBSCRIPTION_SUCCESS = By.id("success-subscribe");
    private static final By SCROLL_UP_ARROW = By.id("scrollUp");

    private static final By CATEGORY_HEADER = By.xpath("//div[@class='left-sidebar']/h2");
    private static final By BRANDS_HEADER = By.xpath("//h2[normalize-space()='Brands']");

    private static final By CONTINUE_SHOPPING_BUTTON = By.xpath("//button[normalize-space()='Continue Shopping']");
    private static final By VIEW_CART_IN_MODAL = By.xpath("//div[@id='cartModal']//a[@href='/view_cart']");

    protected final WebDriver driver;
    protected final ElementActions actions;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    @Step("Open the Signup / Login page")
    public LoginPage goToLoginPage() {
        actions.click(LOGIN_LINK);
        return new LoginPage(driver);
    }

    @Step("Open the Products page")
    public ProductsPage goToProductsPage() {
        actions.click(PRODUCTS_LINK);
        return new ProductsPage(driver);
    }

    @Step("Open the Cart page")
    public CartPage goToCartPage() {
        actions.click(CART_LINK);
        return new CartPage(driver);
    }

    @Step("Open the Contact Us page")
    public ContactUsPage goToContactUsPage() {
        actions.click(CONTACT_US_LINK);
        return new ContactUsPage(driver);
    }

    @Step("Open the Test Cases page")
    public TestCasesPage goToTestCasesPage() {
        actions.click(TEST_CASES_LINK);
        return new TestCasesPage(driver);
    }

    @Step("Log out")
    public LoginPage logout() {
        actions.click(LOGOUT_LINK);
        return new LoginPage(driver);
    }

    @Step("Delete the account")
    public AccountResultPage deleteAccount() {
        actions.click(DELETE_ACCOUNT_LINK);
        return new AccountResultPage(driver);
    }

    public String getLoggedInText() {
        return actions.getText(LOGGED_IN_AS);
    }

    public String getCurrentUrl() {
        return actions.getCurrentUrl();
    }

    public void waitForUrlContains(String fragment) {
        actions.waitForUrlContains(fragment);
    }

    @Step("Scroll to the bottom of the page")
    public void scrollToBottom() {
        actions.scrollToBottom();
    }

    @Step("Scroll to the top of the page without the arrow button")
    public void scrollToTop() {
        actions.scrollToTop();
    }

    @Step("Click the 'scroll up' arrow button")
    public void clickScrollUpArrow() {
        actions.click(SCROLL_UP_ARROW);
    }

    public void waitUntilScrolledToTop() {
        actions.waitUntilScrolledToTop();
    }

    public long getScrollPosition() {
        return actions.getScrollPosition();
    }

    public boolean isSubscriptionSectionVisible() {
        return actions.isDisplayed(SUBSCRIPTION_TITLE);
    }

    @Step("Subscribe to the newsletter with {email}")
    public void subscribe(String email) {
        actions.type(SUBSCRIPTION_INPUT, email);
        actions.click(SUBSCRIBE_BUTTON);
    }

    public boolean isSubscriptionSuccessVisible() {
        return actions.isDisplayed(SUBSCRIPTION_SUCCESS);
    }

    public String getSubscriptionSuccessText() {
        return actions.getText(SUBSCRIPTION_SUCCESS);
    }

    public String getCategoryHeaderText() {
        return actions.getText(CATEGORY_HEADER);
    }

    @Step("Open category group {parent} and sub-category {subCategoryId}")
    public ProductsPage openCategory(String parent, int subCategoryId) {
        actions.click(By.xpath("//a[@href='#" + parent + "']"));
        actions.click(By.xpath("//div[@id='" + parent + "']//a[@href='/category_products/" + subCategoryId + "']"));
        return new ProductsPage(driver);
    }

    public boolean isBrandsSectionVisible() {
        return actions.isDisplayed(BRANDS_HEADER);
    }

    @Step("Open brand {brand}")
    public ProductsPage openBrand(String brand) {
        actions.click(By.xpath("//a[@href='/brand_products/" + brand + "']"));
        return new ProductsPage(driver);
    }

    @Step("Click 'Continue Shopping' in the modal")
    public void continueShopping() {
        actions.click(CONTINUE_SHOPPING_BUTTON);
    }

    @Step("Click 'View Cart' in the modal")
    public CartPage viewCartFromModal() {
        actions.click(VIEW_CART_IN_MODAL);
        return new CartPage(driver);
    }
}
