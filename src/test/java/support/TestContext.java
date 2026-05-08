package support;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class TestContext {

    public static final String BASE_URL = "https://www.saucedemo.com/";

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final ThreadLocal<WebDriverWait> WAIT = new ThreadLocal<>();
    private static final ThreadLocal<Map<String, BigDecimal>> ITEM_PRICES =
            ThreadLocal.withInitial(HashMap::new);

    private TestContext() {
    }

    public static void setDriver(WebDriver driver, WebDriverWait wait) {
        DRIVER.set(driver);
        WAIT.set(wait);
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static WebDriverWait getWait() {
        return WAIT.get();
    }

    public static void clear() {
        DRIVER.remove();
        WAIT.remove();
        ITEM_PRICES.remove();
    }

    public static BigDecimal parsePrice(String priceText) {
        return new BigDecimal(priceText.replace("$", "").trim());
    }

    public static By byDataTestOrId(String value) {
        return By.cssSelector("[data-test='" + value + "'],#" + value);
    }

    public static WebElement waitForVisible(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(By locator) {
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static List<WebElement> waitForAllVisible(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public static Optional<WebElement> findOptional(By locator) {
        try {
            return Optional.of(getDriver().findElement(locator));
        } catch (NoSuchElementException ex) {
            return Optional.empty();
        }
    }

    public static void putItemPrice(String itemName, BigDecimal price) {
        ITEM_PRICES.get().put(itemName, price);
    }

    public static BigDecimal getItemPrice(String itemName) {
        return ITEM_PRICES.get().get(itemName);
    }
}
