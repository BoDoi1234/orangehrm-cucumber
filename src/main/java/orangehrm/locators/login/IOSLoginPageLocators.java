package orangehrm.locators.login;

import org.openqa.selenium.By;

import java.util.Map;

public class IOSLoginPageLocators implements LoginPageLocators {
    public final Map<String, By> textFieldLocatorMap = Map.of(
            "username field", By.name("username"),
            "password field", By.name("password")
    );

    public final Map<String, By> buttonLocatorMap = Map.of(
            "login button", By.cssSelector("button[class*='login-button']")
    );

    public final Map<String, By> formLocatorMap = Map.of(
            "login form", By.xpath("//form[@method='post']")
    );

    public final Map<String, By> messageLocatorMap = Map.of(
            "login error content", By.xpath("//*[contains(@class, 'login-form')]//*[contains(@class, 'content--error')]")
    );

    @Override
    public Map<String, By> getTextFieldLocatorMap() {
        return textFieldLocatorMap;
    }

    @Override
    public Map<String, By> getButtonLocatorMap() {
        return buttonLocatorMap;
    }

    @Override
    public Map<String, By> getFormLocatorMap() {
        return formLocatorMap;
    }
}
