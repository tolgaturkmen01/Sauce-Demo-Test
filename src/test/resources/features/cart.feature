Feature: Cart operations

  Background:
    Given I am logged in as "standard_user" with password "secret_sauce"

  @AddMultipleItems
  Scenario: Add multiple items and verify cart has 3 rows
    When I add the following items to the cart from inventory:
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
    And I open the cart page
    Then the cart should list exactly 3 item rows

  @RemoveFromCartPage
  Scenario: Remove product from cart page
    When I add "Sauce Labs Backpack" to the cart from inventory
    And I open the cart page
    And I remove "Sauce Labs Backpack" from the cart page
    Then "Sauce Labs Backpack" should not appear in the cart

  @RemoveFromInventoryPage
  Scenario: Remove product from inventory page and badge disappears
    When I add "Sauce Labs Backpack" to the cart from inventory
    And I remove "Sauce Labs Backpack" from the inventory page
    Then the cart badge should not be visible
