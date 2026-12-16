package utils;

import models.Category;
import models.ContactMessage;
import models.Credentials;
import models.PaymentCard;
import models.Product;
import models.Review;
import models.User;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class TestData {

    private static final String USERS = "testdata/users.json";
    private static final String PRODUCTS = "testdata/products.json";
    private static final String CHECKOUT = "testdata/checkout.json";
    private static final String CONTACT = "testdata/contact.json";
    private static final String NAVIGATION = "testdata/navigation.json";
    private static final String MESSAGES = "testdata/messages.json";

    private TestData() {
    }

    public static User newUser() {
        User template = JsonDataReader.get(USERS, "/user", User.class);
        String prefix = JsonDataReader.getString(USERS, "/emailPrefix");
        String domain = JsonDataReader.getString(USERS, "/emailDomain");
        String unique = System.currentTimeMillis() + "" + ThreadLocalRandom.current().nextInt(100, 999);
        return template.withEmail(prefix + "." + unique + "@" + domain);
    }

    public static Credentials invalidCredentials() {
        return JsonDataReader.get(USERS, "/invalidLogin", Credentials.class);
    }

    public static Product product(String key) {
        return JsonDataReader.get(PRODUCTS, "/products/" + key, Product.class);
    }

    public static String searchTerm() {
        return JsonDataReader.getString(PRODUCTS, "/searchTerm");
    }

    public static String bulkQuantity() {
        return JsonDataReader.getString(PRODUCTS, "/bulkQuantity");
    }

    public static List<String> productDetailLabels() {
        return JsonDataReader.getList(PRODUCTS, "/detailLabels", String.class);
    }

    public static Review review() {
        return JsonDataReader.get(PRODUCTS, "/review", Review.class);
    }

    public static PaymentCard paymentCard() {
        return JsonDataReader.get(CHECKOUT, "/paymentCard", PaymentCard.class);
    }

    public static String orderComment() {
        return JsonDataReader.getString(CHECKOUT, "/orderComment");
    }

    public static ContactMessage contactMessage() {
        return JsonDataReader.get(CONTACT, "/contactMessage", ContactMessage.class);
    }

    public static String subscriptionEmail() {
        return JsonDataReader.getString(CONTACT, "/subscriptionEmail");
    }

    public static List<Category> categories() {
        return JsonDataReader.getList(NAVIGATION, "/categories", Category.class);
    }

    public static List<String> brands() {
        return JsonDataReader.getList(NAVIGATION, "/brands", String.class);
    }

    public static String message(String key) {
        return JsonDataReader.getString(MESSAGES, "/" + key);
    }
}
