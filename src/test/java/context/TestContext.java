package context;

import models.User;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;

public class TestContext {

    private WebDriver driver;
    private User user;
    private String addedProductName;
    private final List<User> usersToCleanUp = new ArrayList<>();

    public WebDriver driver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public User user() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String addedProductName() {
        return addedProductName;
    }

    public void setAddedProductName(String addedProductName) {
        this.addedProductName = addedProductName;
    }

    public void trackForCleanup(User user) {
        usersToCleanUp.add(user);
    }

    public List<User> usersToCleanUp() {
        return usersToCleanUp;
    }
}
