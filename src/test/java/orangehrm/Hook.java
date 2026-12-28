package orangehrm;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import orangehrm.pages.BasePage;
import orangehrm.utils.DriverUtils;
import orangehrm.utils.NativeApplication;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class Hook {
    public static ThreadLocal<WebDriver> remoteWebDriver = new ThreadLocal<>();
    private final Logger logger = LogManager.getLogger(Hook.class);
    private final DriverUtils driverUtils = new DriverUtils();

    @Before
    public void setUpScenario(Scenario scenario) {
        logger.info("Start test {}", scenario.getName());

        if (BasePage.platform.equalsIgnoreCase("desktop")) {
            remoteWebDriver.set(driverUtils.initBrowser());
        } else if (BasePage.platform.equalsIgnoreCase("android-web")) {
            remoteWebDriver.set(driverUtils.initAndroidChromeDriver("emulator-5554", "emulator-5554", "17"));
        } else if (BasePage.platform.equalsIgnoreCase("ios-web")) {
            remoteWebDriver.set(driverUtils.initIosSafariDriver("emulator-5554", "emulator-5554", "17"));
        } else if (BasePage.platform.equalsIgnoreCase("android-native")) {
            remoteWebDriver.set(driverUtils.initAndroidNativeApp("emulator-5554", "emulator-5554", "17", NativeApplication.ORANGEHRM_APP_PACKAGE, NativeApplication.ORANGEHRM_APP_ACTIVITY));
        } else {
            logger.debug("Unsupported platform: {}", BasePage.platform);
        }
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

        Screenshot screenshot;
        if (BasePage.platformIsIOSNative || BasePage.platformIsAndroidNative) {
            screenshot = new AShot()
                    .shootingStrategy(ShootingStrategies.viewportPasting(500))
                    .takeScreenshot(remoteWebDriver.get());
        } else {
            Float dpr = new BasePage(remoteWebDriver.get()).getDeviceDPR();

            screenshot = new AShot()
                    .shootingStrategy(ShootingStrategies.viewportPasting(ShootingStrategies.scaling(dpr), 500))
                    .takeScreenshot(remoteWebDriver.get());
        }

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
