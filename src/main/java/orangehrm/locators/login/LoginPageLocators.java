package orangehrm.locators.login;

import org.openqa.selenium.By;

import java.util.Map;

public interface LoginPageLocators {
    Map<String, By> getTextFieldLocatorMap();

    Map<String, By> getButtonLocatorMap();

    Map<String, By> getFormLocatorMap();
}
