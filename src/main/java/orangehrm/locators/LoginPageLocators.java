package orangehrm.locators;

import org.openqa.selenium.By;

import java.util.Map;

public class LoginPageLocators {
    public static final Map<String, By> textFieldLocatorMap = Map.of(
            "username field", By.name("username"),
            "password field", By.name("password"),
            "login error content", By.xpath("//*[contains(@class, 'login-form')]//*[contains(@class, 'content--error')]")
    );
    public static final Map<String, By> buttonLocatorMap = Map.of(
            "login button", By.cssSelector("button[class*='login-button']")
    );
    public static final Map<String, By> formLocatorMap = Map.of(
            "login form", By.xpath("//form[@method='post']")
    );
    public static final Map<String, By> messageLocatorMap = Map.of(
            "login error content", By.xpath("//*[contains(@class, 'login-form')]//*[contains(@class, 'content--error')]")
    );
}
