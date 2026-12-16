package orangehrm;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import orangehrm.utils.DriverUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.remote.RemoteWebDriver;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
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

    @AfterStep
    void afterStep(Scenario scenario) {
        attachScreenshot(scenario.getLine().toString(), scenario);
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
        Screenshot screenshot = new AShot()
                .shootingStrategy(ShootingStrategies.viewportPasting(500))
                .takeScreenshot(remoteWebDriver.get());

        BufferedImage image = screenshot.getImage();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        try {
            ImageIO.write(image, "png", outputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        byte[] imageBytes = outputStream.toByteArray();

        scenario.attach(imageBytes, "image/png", fileName);
    }
}
