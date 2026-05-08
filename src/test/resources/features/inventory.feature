Feature: Inventory operations

  Background:
    Given I am logged in as "standard_user" with password "secret_sauce"

  @SortLowToHigh
  Scenario: Sort products by low to high and verify cheapest item appears first
    When I sort products by "Price (low to high)"
    Then the first inventory item should be the cheapest by price

  @AddSingleItem
  Scenario: Add single item to cart and verify badge is 1
    When I add "Sauce Labs Backpack" to the cart from inventory
    Then the cart badge should show "1"
