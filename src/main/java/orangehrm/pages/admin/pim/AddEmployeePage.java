package orangehrm.pages.admin.pim;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.pagefactory.ByChained;

public class AddEmployeePage extends PimPage {
    private final Logger logger = LogManager.getLogger(AddEmployeePage.class);
    private final By firstNameInputLocator = new ByChained(getInputTextByLabel("Employee Full Name"), By.xpath(".//input[contains(@class, 'firstname')]"));
    private final By middleNameInputLocator = new ByChained(getInputTextByLabel("Employee Full Name"), By.xpath(".//input[contains(@class, 'middlename')]"));
    private final By lastNameInputLocator = new ByChained(getInputTextByLabel("Employee Full Name"), By.xpath(".//input[contains(@class, 'lastname')]"));
    private final By employeeIdInputLocator = new ByChained(getInputTextByLabel("Employee Id"), By.xpath(".//input[contains(@class, 'input')]"));
    private final By createLoginSwitchInputLocator = By.xpath("//form//*[text()='Create Login Details']/parent::*//*[contains(@class, 'switch-input')]");
    private final By userNameInputLocator = new ByChained(getInputTextByLabel("Username"), By.xpath(".//input[contains(@class, 'input')]"));
    private final By enabledRadioButton = getInputRadioButtonByStatus("Enabled");
    private final By disableRadioButton = getInputRadioButtonByStatus("Disabled");
    private final By passwordInputLocator = new ByChained(getInputTextByLabel("Password"), By.xpath(".//input[contains(@class, 'input')]"));
    private final By confirmPasswordInputLocator = new ByChained(getInputTextByLabel("Password"), By.xpath(".//input[contains(@class, 'input')]"));

    public AddEmployeePage(WebDriver driver) {
        super(driver);
    }

    public boolean test() {
        return waitForElementVisibility(createLoginSwitchInputLocator).isEnabled();
    }
}