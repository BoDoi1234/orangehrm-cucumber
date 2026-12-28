package orangehrm.locators;

import io.cucumber.core.exception.CucumberException;
import orangehrm.locators.login.AndroidLoginPageLocators;
import orangehrm.locators.login.IOSLoginPageLocators;
import orangehrm.locators.login.LoginPageLocators;
import orangehrm.locators.login.WebLoginPageLocators;
import orangehrm.locators.permission_popup.AndroidPermissionPopupLocators;
import orangehrm.locators.permission_popup.IOSPermissionPopupLocators;
import orangehrm.locators.permission_popup.PermissionPopupLocators;
import orangehrm.pages.BasePage;

public class LocatorRegistry {
    public static LoginPageLocators getLoginPageLocators() {
        if (BasePage.platformIsAndroidNative) {
            return new AndroidLoginPageLocators();
        } else if (BasePage.platformIsIOSNative) {
            return new IOSLoginPageLocators();
        } else {
            return new WebLoginPageLocators();
        }
    }

    public static PermissionPopupLocators getPermissionPopupLocator() {
        if (BasePage.platformIsAndroidNative) {
            return new AndroidPermissionPopupLocators();
        } else if (BasePage.platformIsIOSNative) {
            return new IOSPermissionPopupLocators();
        } else {
            throw new CucumberException("Permission popup currently supports for Android & IOS only!");
        }
    }
}
