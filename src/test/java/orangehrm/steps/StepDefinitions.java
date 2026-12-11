package orangehrm.steps;

import io.cucumber.java.en.*;
import orangehrm.Hook;
import orangehrm.pages.BasePage;
import orangehrm.utils.TestDataHelper;

public class StepDefinitions {
    BasePage basePage = new BasePage(Hook.remoteWebDriver.get());

    @Given("the user opens {string}")
    public void the_user_opens_url(String url) {
        basePage.openUrl(TestDataHelper.getTestDataOf(url));
    }

    @Then("the user is redirected to {string}")
    public void theUserIsRedirected(String pageName) {
        basePage.verifyExpectedPage(pageName);
    }
}
