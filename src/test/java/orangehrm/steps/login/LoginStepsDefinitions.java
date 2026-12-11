package orangehrm.steps.login;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import orangehrm.Hook;
import orangehrm.pages.authentication.LoginPage;

public class LoginStepsDefinitions {
    LoginPage loginPage = new LoginPage(Hook.remoteWebDriver.get());

    @When("the user inputs {string} into {string} on login page")
    public void the_user_inputs_value_into_textbox_on_login_page(String value, String textboxName) {
        loginPage.inputValueIntoTextField(value, textboxName);
    }

    @And("the user {string} on {string} {string} on login page")
    public void theUserActionOnElementOnLoginPage(String action, String elementName, String elementType) {
        loginPage.interact(action, elementName, elementType);
    }
}
