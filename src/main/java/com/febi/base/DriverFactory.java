package com.febi.base;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.febi.utils.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {}

    public static void initDriver() {
        String browser = ConfigReader.get("browser");
        boolean headless = ConfigReader.getBoolean("headless");
        WebDriver driver;

        switch (browser.toLowerCase()) {
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = new FirefoxOptions();
                if (headless) options.addArguments("-headless");
                driver = new FirefoxDriver(options);
            }
            case "edge" -> {
                WebDriverManager.edgedriver().setup();
                EdgeOptions options = new EdgeOptions();
                if (headless) options.addArguments("--headless=new");
                driver = new EdgeDriver(options);
            }
            default -> {
                WebDriverManager.chromedriver().setup();
//                File adblocker = new File("C:\\Users\\sufiy\\OneDrive\\Desktop\\Automation\\febi-ui-automation\\GIGHMMPIOBKLFEPJOCNAMGKKBIGLIDOM_6_41_1_0.crx");
                ChromeOptions options = new ChromeOptions();
//                options.addExtensions(adblocker);
                options.addArguments("--remote-allow-origins=*");
                options.addArguments("--start-maximized");
                options.addArguments("--disable-notifications");
                options.addArguments("--disable-popup-blocking");
                options.addArguments("--disable-infobars");
                // Disable ads related settings
                Map<String, Object> prefs = new HashMap<>();

                // Block notifications
                prefs.put("profile.default_content_setting_values.notifications", 2);

                // Disable geolocation popup
                prefs.put("profile.default_content_setting_values.geolocation", 2);

                // Disable media popup
                prefs.put("profile.default_content_setting_values.media_stream", 2);

                // Enable ad blocking behavior
                prefs.put("profile.managed_default_content_settings.images", 1);

                options.setExperimentalOption("prefs", prefs);

                // Optional stability options
                options.addArguments("--disable-extensions");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--no-sandbox");
                options.addArguments("--remote-allow-origins=*");
                if (headless) options.addArguments("--headless=new");
                driver = new ChromeDriver(options);
            }
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait")));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getInt("page.load.timeout")));
        DRIVER.set(driver);
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
        }
    }
}
