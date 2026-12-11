package orangehrm;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import orangehrm.utils.DriverUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.remote.RemoteWebDriver;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;
import ru.yandex.qatools.ashot.shooting.ShootingStrategy;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Hook {
    public static ThreadLocal<RemoteWebDriver> remoteWebDriver = new ThreadLocal<>();
    private final Logger logger = LogManager.getLogger(Hook.class);
    private final DriverUtils driverUtils = new DriverUtils();

    @Before
    public void setUpScenario(Scenario scenario) {
        logger.info("Start test {}", scenario.getName());
        remoteWebDriver.set(driverUtils.initBrowser());
    }

    @After
    public void tearDownScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            attachScreenshot(scenario.getName(), scenario);
        }
        logger.info("Finish test {}", scenario.getName());
        driverUtils.quitBrowser(remoteWebDriver.get());
    }

    private void attachScreenshot(String fileName, Scenario scenario) {
        Screenshot shot = new AShot()
                .shootingStrategy(ShootingStrategies.viewportPasting(500))
                .takeScreenshot(remoteWebDriver.get());
        
        try {
            File path = new File("./target/screenshot/");
            String absolutePath = "./target/screenshot/" + fileName + ".png";
            path.mkdirs();
            ImageIO.write(shot.getImage(), "PNG", new File(absolutePath));
            Allure.attachment(fileName, ".png", fileName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
