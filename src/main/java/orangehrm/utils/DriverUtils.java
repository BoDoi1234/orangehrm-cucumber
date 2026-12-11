package orangehrm.utils;

import orangehrm.pages.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jspecify.annotations.NonNull;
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
    private final Logger logger = LogManager.getLogger(DriverUtils.class);
    public static final String downloadDir = Path.of(System.getProperty("user.dir"), "download").toString();

    public RemoteWebDriver initBrowser() {
        logger.info("Start Initial Browser");

        RemoteWebDriver driver;
        if (BasePage.runEnv.equalsIgnoreCase("docker")) {
            try {
                driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), browserName.equals("chrome") ? createChromeOptions() : browserName.equals("firefox") ? createFirefoxOptions() : createEdgeOptions());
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

    public void quitBrowser(WebDriver driver) {
        if (driver != null) {
            logger.info("End Session: {}\n", driver.getWindowHandle());
            driver.quit();
        }
    }
}
