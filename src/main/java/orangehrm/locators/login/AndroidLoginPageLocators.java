package orangehrm.locators.login;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import java.util.Map;

public class AndroidLoginPageLocators implements LoginPageLocators {
    public final Map<String, By> textFieldLocatorMap = Map.of(
            "username field", AppiumBy.xpath("(//android.view.View[@text=\"Username\"]/following-sibling::*)[1]/android.widget.EditText"),
            "password field", AppiumBy.xpath("(//android.view.View[@text=\"Password\"]/following-sibling::*)[1]/android.widget.EditText")
    );

    public final Map<String, By> buttonLocatorMap = Map.of(
            "login button", AppiumBy.xpath("//android.widget.Button[@text=\"Login\"]")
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
