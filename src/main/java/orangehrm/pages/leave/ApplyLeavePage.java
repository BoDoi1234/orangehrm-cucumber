package orangehrm.pages.leave;

import orangehrm.pages.component.Calendar;
import orangehrm.pages.component.Toast;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.pagefactory.ByChained;

public class ApplyLeavePage extends LeavePage {
    private final Logger logger = LogManager.getLogger(ApplyLeavePage.class);
    private final By leaveTypeSelector = new ByChained(getLocatorByLabel("Leave Type"), By.xpath("./*[contains(@class, 'select-wrapper')]"));
    private final By fromDateSelector = new ByChained(getLocatorByLabel("From Date"), By.xpath("./*[contains(@class, 'date-wrapper')]"));
    private final By toDateSelector = new ByChained(getLocatorByLabel("To Date"), By.xpath("./*[contains(@class, 'date-wrapper')]"));
    private final By leaveBalanceSelector = new ByChained(getLocatorByLabel("Leave Balance"), By.xpath("./p"));
    private final By applyFormButton = getFormActionsByText("Apply");

    public ApplyLeavePage(WebDriver driver) {
        super(driver);
    }

    public void clickLeaveTypeSelector() {
        click(leaveTypeSelector);
        logger.info("Click leave type select\n");
    }

    public void selectLeaveType(String leaveType) {
        clickLeaveTypeSelector();
        By leaveTypeDropDown = new ByChained(leaveTypeSelector, getDynamicXpath("./*[@role='listbox']//*[text()='%s']", leaveType));

        click(leaveTypeDropDown);
        logger.info("Select Leave Type: {}\n", leaveType);
    }

    public Calendar clickFromDateSelector() {
        click(fromDateSelector);
        logger.info("Click From Date Input\n");
        return new Calendar(driver);
    }

    public Calendar clickToDateSelector() {
        click(toDateSelector);
        logger.info("Click To Date Input\n");
        return new Calendar(driver);
    }

    public String getLeaveBalanceText() {
        String leaveBalanceText = getText(leaveBalanceSelector);
        logger.info("Leave Balance Text: {}\n", leaveBalanceText);
        return leaveBalanceText;
    }

    public String getLeaveBalanceTextAfterSelectDate() {
        String oldLeaveBalanceText = getLeaveBalanceText();
        String leaveBalanceText = getTextWhenChangeForm(leaveBalanceSelector, oldLeaveBalanceText);
        logger.info("Leave Balance Text After Select Date: {}\n", leaveBalanceText);
        return leaveBalanceText;
    }

    public Toast applyLeaveBalance() {
        click(applyFormButton);
        return new Toast(driver);
    }
}
