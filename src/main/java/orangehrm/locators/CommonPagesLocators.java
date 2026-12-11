package orangehrm.locators;

import org.openqa.selenium.By;

import java.util.Map;

public class CommonPagesLocators {
    public static Map<String, By> pageLocatorMap = Map.of(
            "dashboard page", By.xpath("//h6[contains(@class, 'breadcrumb')]")
    );
}
