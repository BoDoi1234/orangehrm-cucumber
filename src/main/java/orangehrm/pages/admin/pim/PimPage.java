package orangehrm.pages.admin.pim;

import orangehrm.pages.layout.BaseLayoutPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PimPage extends BaseLayoutPage {
    private final Logger logger = LogManager.getLogger(PimPage.class);
    protected static final String LABEL_INPUT_TEXT_XPATH = "/form//label[text()='%s']/parent::*/following-sibling::*";
    protected static final String STATUS_INPUT_RADIO_XPATH = "//form//label[text()='Status']/parent::*/following-sibling::*//label[text()='%s']";
    protected static final String FORM_ACTIONS_XPATH = "//form//*[contains(@class, 'form-actions')]/button[text()=' %s ']";

    public PimPage(WebDriver driver) {
        super(driver);
    }

    public AddEmployeePage clickAddEmployeeButton() {
        topbarNavigationPanel.clickNavigationButton("Add Employee");
        logger.info("Click Add Employee button\n");
        return new AddEmployeePage(driver);
    }

    protected By getInputTextByLabel(String label) {
        return getDynamicXpath(LABEL_INPUT_TEXT_XPATH, label);
    }

    protected By getInputRadioButtonByStatus(String status) {
        return getDynamicXpath(STATUS_INPUT_RADIO_XPATH, status);
    }

    protected By getFormActionsByText(String text) {
        return getDynamicXpath(FORM_ACTIONS_XPATH, text);
    }
}
