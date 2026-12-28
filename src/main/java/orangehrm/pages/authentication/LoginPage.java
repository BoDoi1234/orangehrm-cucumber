package orangehrm.pages.authentication;

import orangehrm.locators.LocatorRegistry;
import orangehrm.locators.login.LoginPageLocators;
import orangehrm.pages.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class LoginPage extends BasePage {
    private final Logger logger = LogManager.getLogger(LoginPage.class);
    private final LoginPageLocators loginPageLocators = LocatorRegistry.getLoginPageLocators();
    private final Map<String, By> textFieldLocator = loginPageLocators.getTextFieldLocatorMap();
    private final Map<String, By> buttonLocator = loginPageLocators.getButtonLocatorMap();
    private final Map<String, By> formLocator = loginPageLocators.getFormLocatorMap();
    private final By loginButton = buttonLocator.get("login button");
    private final By loginErrorContent = formLocator.get("login error content");
    private final By loginForm = textFieldLocator.get("login form");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void inputValueIntoTextField(String value, String textboxName) {
        inputTextInToTextBox(textFieldLocator.get(textboxName), value);
        logger.info("Input {} into {}\n", value, textboxName);
    }

    public void interact(String action, String elementName, String elementType) {
        interactWithElementBy(action, buttonLocator.get(elementName + " " + elementType));
        logger.info("{} successfully on {} {}\n", action, elementName, elementType);
    }

    private void clickLoginButton() {
        click(loginButton);
        logger.info("Click login button\n");
    }

    private void submitFormLogin() {
        submitForm(loginForm);
        logger.info("Submit form login\n");
    }

    public boolean checkLoginButtonIsEnabled() {
        boolean isEnabled = isElementEnabled(loginButton);
        logger.info("Login button {} enabled\n", isEnabled ? "is" : "is not");
        return isEnabled;
    }

    public String getMessageError() {
        String messageError = getText(loginErrorContent);
        logger.info("Message error is: {}\n", messageError);
        return messageError;
    }

    public String getBackgroundColorOfLoginButton() {
        String backgroundColorOfLoginButton = getCssValueOf(loginButton, "background-color");
        logger.info("Background color of Login button is {}\n", backgroundColorOfLoginButton);
        return backgroundColorOfLoginButton;
    }

    public String getColorOfLoginButton() {
        String colorOfLoginButton = getCssValueOf(loginButton, "color");
        logger.info("Color of Login button is {}\n", colorOfLoginButton);
        return colorOfLoginButton;
    }
}
