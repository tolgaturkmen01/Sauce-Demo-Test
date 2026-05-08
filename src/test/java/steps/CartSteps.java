package steps;

import java.util.List;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import support.TestContext;

public class CartSteps {

    @Then("the cart should list exactly {int} item rows")
    public void theCartShouldListExactlyItemRows(int expectedRows) {
        List<WebElement> rows = TestContext.getDriver().findElements(By.cssSelector("[data-test='inventory-item'],.cart_item"));
        Assert.assertEquals(rows.size(), expectedRows, "Unexpected number of cart item rows.");
    }

    @And("I remove {string} from the cart page")
    public void iRemoveFromTheCartPage(String itemName) {
        String slug = toInventorySlug(itemName);
        clickWithFallback(By.cssSelector("[data-test='remove-" + slug + "'],#remove-" + slug));
    }

    @And("I remove {string} from the inventory page")
    public void iRemoveFromTheInventoryPage(String itemName) {
        String slug = toInventorySlug(itemName);
        clickWithFallback(By.cssSelector("[data-test='remove-" + slug + "'],#remove-" + slug));
    }

    @Then("{string} should not appear in the cart")
    public void shouldNotAppearInTheCart(String itemName) {
        List<WebElement> matchingItems = TestContext.getDriver().findElements(By.xpath(
                "//*[(@data-test='inventory-item-name' or contains(@class,'inventory_item_name')) and text()='" + itemName + "']"));
        Assert.assertTrue(matchingItems.isEmpty(), "Item is still present in the cart.");
    }

    private String toInventorySlug(String itemName) {
        return itemName.toLowerCase().replace(" ", "-");
    }

    private void clickWithFallback(By locator) {
        WebElement element = TestContext.waitForClickable(locator);
        clickWithFallback(element);
    }

    private void clickWithFallback(WebElement element) {
        try {
            element.click();
        } catch (Exception clickFailure) {
            ((JavascriptExecutor) TestContext.getDriver()).executeScript("arguments[0].click();", element);
        }
    }
}
