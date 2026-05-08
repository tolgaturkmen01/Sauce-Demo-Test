package steps;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import support.TestContext;

public class InventorySteps {

    @Given("I am logged in as {string} with password {string}")
    public void iAmLoggedInAsWithPassword(String username, String password) {
        TestContext.waitForVisible(TestContext.byDataTestOrId("username")).sendKeys(username);
        TestContext.waitForVisible(TestContext.byDataTestOrId("password")).sendKeys(password);
        TestContext.waitForClickable(TestContext.byDataTestOrId("login-button")).click();
        TestContext.waitForVisible(TestContext.byDataTestOrId("inventory-container"));
    }

    @When("I sort products by {string}")
    public void iSortProductsBy(String sortLabel) {
        WebElement sortDropdown = TestContext.waitForVisible(TestContext.byDataTestOrId("product-sort-container"));
        new Select(sortDropdown).selectByVisibleText(sortLabel);
    }

    @Then("the first inventory item should be the cheapest by price")
    public void theFirstInventoryItemShouldBeTheCheapestByPrice() {
        List<WebElement> prices = TestContext.waitForAllVisible(By.cssSelector("[data-test='inventory-item-price']"));
        List<BigDecimal> numericPrices = prices.stream()
                .map(WebElement::getText)
                .map(TestContext::parsePrice)
                .toList();

        BigDecimal firstPrice = numericPrices.getFirst();
        BigDecimal minPrice = numericPrices.stream().min(Comparator.naturalOrder()).orElseThrow();
        Assert.assertEquals(firstPrice, minPrice, "First item price should be the cheapest after low-to-high sort.");
    }

    @When("I add {string} to the cart from inventory")
    public void iAddToTheCartFromInventory(String itemName) {
        rememberInventoryPrice(itemName);
        String slug = toInventorySlug(itemName);
        if (!TestContext.getDriver().getCurrentUrl().contains("inventory")) {
            TestContext.getDriver().get("https://www.saucedemo.com/inventory.html");
        }
        By addBy = By.cssSelector("[data-test='add-to-cart-" + slug + "'],#add-to-cart-" + slug);
        clickWithFallback(addBy);
        TestContext.getWait().until(driver -> !driver.findElements(
                By.cssSelector("[data-test='remove-" + slug + "'],#remove-" + slug)).isEmpty());
    }

    @When("I add the following items to the cart from inventory:")
    public void iAddTheFollowingItemsToTheCartFromInventory(DataTable dataTable) {
        for (String itemName : dataTable.asList()) {
            iAddToTheCartFromInventory(itemName);
        }
    }

    @Then("the cart badge should show {string}")
    public void theCartBadgeShouldShow(String expectedBadge) {
        WebElement badge = waitForVisibleWithFallback(
                By.cssSelector("[data-test='shopping-cart-badge']"),
                By.cssSelector(".shopping_cart_badge"));
        Assert.assertEquals(badge.getText(), expectedBadge, "Cart badge count mismatch.");
    }

    @Then("the cart badge should not be visible")
    public void theCartBadgeShouldNotBeVisible() {
        boolean invisible = TestContext.getWait().until(driver ->
                driver.findElements(By.cssSelector("[data-test='shopping-cart-badge'],.shopping_cart_badge")).isEmpty());
        Assert.assertTrue(invisible, "Cart badge is still visible.");
    }

    @And("I open the cart page")
    public void iOpenTheCartPage() {
        TestContext.getDriver().get("https://www.saucedemo.com/cart.html");
        TestContext.getWait().until(ExpectedConditions.urlContains("cart"));
        waitForVisibleWithFallback(
                By.cssSelector("[data-test='cart-list']"),
                By.cssSelector(".cart_list"));
    }

    private void rememberInventoryPrice(String itemName) {
        WebElement itemCard = findItemCard(itemName);
        String priceText = itemCard.findElement(By.cssSelector("[data-test='inventory-item-price']")).getText();
        TestContext.putItemPrice(itemName, TestContext.parsePrice(priceText));
    }

    private String toInventorySlug(String itemName) {
        return itemName.toLowerCase().replace(" ", "-");
    }

    private WebElement waitForVisibleWithFallback(By primary, By fallback) {
        try {
            return TestContext.waitForVisible(primary);
        } catch (TimeoutException ignored) {
            return TestContext.waitForVisible(fallback);
        }
    }

    private WebElement findItemCard(String itemName) {
        return TestContext.getDriver().findElement(By.xpath(
                "//*[(@data-test='inventory-item-name' or contains(@class,'inventory_item_name')) and text()='" + itemName
                        + "']/ancestor::*[@data-test='inventory-item' or contains(@class,'inventory_item')]"));
    }

    private void clickWithFallback(WebElement element) {
        try {
            element.click();
        } catch (Exception clickFailure) {
            ((JavascriptExecutor) TestContext.getDriver()).executeScript("arguments[0].click();", element);
        }
    }

    private void clickWithFallback(By locator) {
        WebElement element = TestContext.waitForClickable(locator);
        clickWithFallback(element);
    }
}
