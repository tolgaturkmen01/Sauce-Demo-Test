Feature: Checkout operations

  Background:
    Given I am logged in as "standard_user" with password "secret_sauce"

  @CheckoutSuccess
  Scenario: Complete checkout successfully
    When I add "Sauce Labs Backpack" to the cart from inventory
    And I open the cart page
    And I proceed to checkout
    And I fill checkout information with first name "John", last name "Doe", and postal code "12345"
    And I continue to checkout overview
    And I finish the checkout
    Then I should see the order success message "Thank you for your order!"

  @CheckoutFirstNameValidation
  Scenario: Validate checkout form when first name is missing
    When I add "Sauce Labs Backpack" to the cart from inventory
    And I open the cart page
    And I proceed to checkout
    And I fill checkout information with first name "", last name "Doe", and postal code "12345"
    And I continue to checkout overview
    Then I should see the checkout error message "Error: First Name is required"

  @CheckoutPriceCalculation
  Scenario: Validate item total equals sum of added item prices
    When I add "Sauce Labs Backpack" to the cart from inventory
    And I add "Sauce Labs Bike Light" to the cart from inventory
    And I open the cart page
    And I proceed to checkout
    And I fill checkout information with first name "John", last name "Doe", and postal code "12345"
    And I continue to checkout overview
    Then the item total should equal the sum of:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
