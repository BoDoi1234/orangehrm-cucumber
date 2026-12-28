package orangehrm.locators.permission_popup;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import java.util.Map;

public class AndroidPermissionPopupLocators implements PermissionPopupLocators {
    public final Map<String, By> buttonLocatorMap = Map.of(
            "deny", AppiumBy.xpath("//android.widget.Button[@text=\"Deny\"]"),
            "allow access", AppiumBy.xpath("//android.widget.Button[@text=\"Allow Access\"]")
    );

    @Override
    public Map<String, By> getButtonLocatorMap() {
        return buttonLocatorMap;
    }
}
