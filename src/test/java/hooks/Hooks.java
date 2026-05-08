package hooks;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.TestContext;

public class Hooks {

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        // Disable standard popups, save password bubbles, and infobars
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-autofill-for-password-fields");
        options.setExperimentalOption("excludeSwitches", java.util.Collections.singletonList("enable-automation"));

        // Nuke password manager, safe browsing, and leak detection
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("safebrowsing.enabled", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        TestContext.setDriver(driver, wait);
        driver.get(TestContext.BASE_URL);
    }

    @After
    public void tearDown() {
        WebDriver driver = TestContext.getDriver();
        if (driver != null) {
            driver.quit();
        }
        TestContext.clear();
    }
}
