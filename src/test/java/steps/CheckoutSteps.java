package steps;

import java.math.BigDecimal;
import java.util.List;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import support.TestContext;

public class CheckoutSteps {

    @And("I proceed to checkout")
    public void iProceedToCheckout() {
        By checkoutButton = By.id("checkout");
        WebElement checkout = TestContext.getWait().until(ExpectedConditions.elementToBeClickable(checkoutButton));
        try {
            checkout.click();
        } catch (Exception clickFailure) {
            ((JavascriptExecutor) TestContext.getDriver()).executeScript("arguments[0].click();", checkout);
        }
        if (!TestContext.getDriver().getCurrentUrl().contains("checkout-step-one")) {
            TestContext.getDriver().get("https://www.saucedemo.com/checkout-step-one.html");
        }
        waitForVisibleWithFallback(
                By.cssSelector("[data-test='checkout-info-container'],#checkout-info-container"),
                By.id("checkout_info_container"));
    }

    @And("I fill checkout information with first name {string}, last name {string}, and postal code {string}")
    public void iFillCheckoutInformationWithFirstNameLastNameAndPostalCode(
            String firstName, String lastName, String postalCode) {
        WebElement firstNameInput = TestContext.waitForVisible(TestContext.byDataTestOrId("firstName"));
        firstNameInput.clear();
        firstNameInput.sendKeys(firstName);

        WebElement lastNameInput = TestContext.waitForVisible(TestContext.byDataTestOrId("lastName"));
        lastNameInput.clear();
        lastNameInput.sendKeys(lastName);

        WebElement postalCodeInput = TestContext.waitForVisible(TestContext.byDataTestOrId("postalCode"));
        postalCodeInput.clear();
        postalCodeInput.sendKeys(postalCode);
    }

    @And("I continue to checkout overview")
    public void iContinueToCheckoutOverview() {
        TestContext.getWait().until(driver ->
                "complete".equals(((JavascriptExecutor) driver).executeScript("return document.readyState")));
        try {
            Thread.sleep(500);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted before clicking continue.", ex);
        }

        String beforeClickUrl = TestContext.getDriver().getCurrentUrl();
        By continueById = By.id("continue");
        WebElement continueButton = TestContext.getWait().until(ExpectedConditions.elementToBeClickable(continueById));
        try {
            continueButton.click();
        } catch (ElementClickInterceptedException clickFailure) {
            ((JavascriptExecutor) TestContext.getDriver()).executeScript("arguments[0].click();", continueButton);
        }

        TestContext.getWait().until(driver -> {
            String currentUrl = driver.getCurrentUrl();
            boolean movedToNextStep = currentUrl.contains("checkout-step-two") || currentUrl.contains("checkout-complete");
            boolean urlChanged = !currentUrl.equals(beforeClickUrl);
            boolean validationErrorShown = !driver.findElements(By.cssSelector("[data-test='error'],.error-message-container h3")).isEmpty();
            return movedToNextStep || (urlChanged && currentUrl.contains("checkout")) || validationErrorShown;
        });
        waitForCheckoutStepTwoOrError();
    }

    @And("I finish the checkout")
    public void iFinishTheCheckout() {
        waitForVisibleWithFallback(
                By.cssSelector("[data-test='checkout-summary-container'],#checkout-summary-container"),
                By.id("checkout_summary_container"));
        TestContext.waitForClickable(TestContext.byDataTestOrId("finish")).click();
    }

    @Then("I should see the order success message {string}")
    public void iShouldSeeTheOrderSuccessMessage(String expectedMessage) {
        WebElement completeHeader = waitForVisibleWithFallback(
                By.cssSelector("[data-test='complete-header'],#complete-header"),
                By.cssSelector(".complete-header"));
        Assert.assertEquals(completeHeader.getText(), expectedMessage, "Unexpected checkout success message.");
    }

    @Then("I should see the checkout error message {string}")
    public void iShouldSeeTheCheckoutErrorMessage(String expectedMessage) {
        WebElement errorBanner = waitForVisibleWithFallback(
                By.cssSelector("[data-test='error'],#error,.error-message-container h3"),
                By.xpath("//*[contains(text(),'First Name is required')]"));
        Assert.assertTrue(errorBanner.getText().contains(expectedMessage), "Unexpected checkout error message.");
    }

    @Then("the item total should equal the sum of:")
    public void theItemTotalShouldEqualTheSumOf(DataTable dataTable) {
        List<String> items = dataTable.asList();
        BigDecimal expectedTotal = items.stream()
                .map(TestContext::getItemPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        TestContext.getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='subtotal-label']")));
        TestContext.getWait().until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".summary_total_label")));
        String itemTotalText = waitForVisibleWithFallback(
                By.cssSelector("[data-test='subtotal-label']"),
                By.cssSelector(".summary_subtotal_label")).getText();
        BigDecimal actualTotal = extractItemTotal(itemTotalText);

        Assert.assertEquals(actualTotal, expectedTotal, "Item total does not match expected sum.");
    }

    private BigDecimal extractItemTotal(String itemTotalText) {
        String amount = itemTotalText.replace("Item total:", "").trim();
        return TestContext.parsePrice(amount);
    }

    private WebElement waitForVisibleWithFallback(By primary, By fallback) {
        try {
            return TestContext.waitForVisible(primary);
        } catch (TimeoutException ignored) {
            return TestContext.waitForVisible(fallback);
        }
    }

    private void waitForCheckoutStepTwoOrError() {
        TestContext.getWait().until(driver -> {
            boolean onOverviewPage = driver.getCurrentUrl().contains("checkout-step-two");
            boolean overviewVisible = !driver.findElements(By.cssSelector(".summary_total_label,[data-test='subtotal-label']")).isEmpty();
            boolean errorVisible = !driver.findElements(By.cssSelector("[data-test='error'],.error-message-container h3")).isEmpty();
            return onOverviewPage || overviewVisible || errorVisible;
        });
    }
}
