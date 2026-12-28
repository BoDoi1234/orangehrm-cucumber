package orangehrm.steps;

import io.cucumber.java.en.*;
import orangehrm.Hook;
import orangehrm.locators.LocatorRegistry;
import orangehrm.locators.permission_popup.PermissionPopupLocators;
import orangehrm.pages.BasePage;
import orangehrm.pages.PermissionPopup;
import orangehrm.utils.TestDataHelper;
import org.openqa.selenium.By;

import static orangehrm.pages.BasePage.platformIsAndroidNative;
import static orangehrm.pages.BasePage.platformIsIOSNative;

public class StepDefinitions {
    BasePage basePage = new BasePage(Hook.remoteWebDriver.get());
    PermissionPopup permissionPopup = new PermissionPopup(Hook.remoteWebDriver.get());

    @Given("the user opens {string}")
    public void the_user_opens_url(String url) {
        basePage.openUrl(TestDataHelper.getTestDataOf(url));
    }

    @Then("the user is redirected to {string}")
    public void theUserIsRedirected(String pageName) {
        // Handle permission pop-up in native
        if (platformIsAndroidNative || platformIsIOSNative) {
            PermissionPopupLocators permissionPopupLocators = LocatorRegistry.getPermissionPopupLocator();
            By allowButtonLocator = permissionPopupLocators.getButtonLocatorMap().get("allow access");
            permissionPopup.click(allowButtonLocator);
        }

        basePage.verifyExpectedPage(pageName);
    }
}
