package orangehrm.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.remote.options.BaseOptions;
import orangehrm.pages.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import static orangehrm.pages.BasePage.browserName;

public class DriverUtils {
    public static final String downloadDir = Path.of(System.getProperty("user.dir"), "download").toString();
    private final Logger logger = LogManager.getLogger(DriverUtils.class);

    private static @NonNull ChromeOptions createChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--window-size=1920,1080");
        if (BasePage.headlessMode) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-shm-size=true");
        }

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir);
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        options.setExperimentalOption("prefs", prefs);

        options.setCapability("browserName", "chrome");
        options.setCapability("acceptInsecureCerts", true);
        options.setCapability("se:downloadsEnabled", true);
        return options;
    }

    private static @NonNull FirefoxOptions createFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--no-sandbox", "--window-size=1920,1080");
        if (BasePage.headlessMode) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-shm-size=true");
        }

        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.dir", downloadDir);
        options.addPreference("browser.download.useDownloadDir", true);
        options.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf,application/octet-stream,text/csv,application/vnd.ms-excel,application/zip");
        options.addPreference("browser.download.manager.showWhenStarting", false);

        options.setCapability("browserName", "firefox");
        options.setCapability("acceptInsecureCerts", true);
        options.setCapability("se:downloadsEnabled", true);
        return options;
    }

    private static @NonNull EdgeOptions createEdgeOptions() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--no-sandbox", "--window-size=1920,1080");
        if (BasePage.headlessMode) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-shm-size=true");
        }

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir);
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        options.setExperimentalOption("prefs", prefs);

        options.setCapability("browserName", "edge");
        options.setCapability("acceptInsecureCerts", true);
        options.setCapability("se:downloadsEnabled", true);
        return options;
    }

    public WebDriver initBrowser() {
        logger.info("Start Initial Browser");

        WebDriver driver;
        if (BasePage.runEnv.equalsIgnoreCase("docker")) {
            try {
                driver = new RemoteWebDriver(new URL("http://localhost:8085"), browserName.equals("chrome") ? createChromeOptions() : browserName.equals("firefox") ? createFirefoxOptions() : createEdgeOptions());
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
        } else {
            switch (browserName) {
                case "chrome":
                    ChromeOptions options = createChromeOptions();
                    driver = new ChromeDriver(options);
                    break;

                case "firefox":
                    driver = new FirefoxDriver();
                    break;

                case "edge":
                    driver = new EdgeDriver();
                    break;

                default:
                    throw new RuntimeException(String.format("Unsupported browser: %s. Allow ['chrome', 'firefox', 'edge']", browserName));
            }
        }

        logger.info("Initial Browser {} {}", browserName, "...");
        return driver;
    }

    public WebDriver initAndroidChromeDriver(String deviceName, String deviceUdid, String platformVersion) {
        Capabilities options = new BaseOptions()
                .amend("platformName", "Android")
                .amend("appium:automationName", "UiAutomator2")
                .amend("appium:deviceName", deviceName)
                .amend("appium:udid", deviceUdid)
                .amend("appium:platformVersion", platformVersion)
                .amend("appium:browserName", "chrome")
                .amend("appium:noReset", false)
                .amend("appium:fullReset", false)
                .amend("appium:newCommandTimeout", 600)
                .amend("appium:nativeWebScreenshot", true);

        try {
            return new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public WebDriver initIosSafariDriver(String deviceName, String deviceUdid, String platformVersion) {
        Capabilities options = new BaseOptions()
                .amend("platformName", "IOS")
                .amend("appium:automationName", "XCUITest")
                .amend("appium:deviceName", deviceName)
                .amend("appium:udid", deviceUdid)
                .amend("appium:platformVersion", platformVersion)
                .amend("appium:browserName", "safari")
                .amend("appium:noReset", false)
                .amend("appium:fullReset", false)
                .amend("appium:newCommandTimeout", 600)
                .amend("appium:nativeWebScreenshot", true);

        try {
            return new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public WebDriver initAndroidNativeApp(String deviceName, String deviceUdid, String platformVersion, String appPackage, String appActivity) {
        Capabilities options = new BaseOptions()
                .amend("platformName", "Android")
                .amend("appium:automationName", "UiAutomator2")
                .amend("appium:deviceName", deviceName)
                .amend("appium:udid", deviceUdid)
                .amend("appium:platformVersion", platformVersion)
                .amend("appium:appPackage", appPackage)
                .amend("appium:appActivity", appActivity)
                .amend("appium:noReset", false)
                .amend("appium:fullReset", false)
                .amend("appium:newCommandTimeout", 600)
                .amend("appium:nativeWebScreenshot", true);

        try {
            return new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public void quitBrowser(WebDriver driver) {
        if (driver != null) {
            logger.info("End Session: {}\n", driver.getWindowHandle());
            driver.quit();
        }
    }
}
