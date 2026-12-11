package orangehrm.pages;

import orangehrm.pages.layout.BaseLayoutPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RecruitmentPage extends BaseLayoutPage {
    private final By clickFirstRecordDownloadButton = By.xpath("(//button//*[contains(@class, 'download')])[1]");

    public RecruitmentPage(WebDriver driver) {
        super(driver);
    }

    public void clickFirstRecordDownloadButton() {
        click(clickFirstRecordDownloadButton);
    }
}
