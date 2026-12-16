Feature: Cart
  As a shopper
  I want to manage the products in my cart
  So that I only buy what I want

  @SEVERITY=blocker
  Scenario: TC12 - Add Products in Cart
    Given I am on the home page
    When I open the Products page
    And I add the "blueTop" product to the cart
    And I continue shopping
    And I add the "menTshirt" product to the cart
    And I view the cart from the popup
    Then the cart shows the "blueTop" product with a single unit
    And the cart shows the "menTshirt" product with a single unit

  @SEVERITY=critical
  Scenario: TC13 - Verify Product quantity in Cart
    Given I am on the home page
    When I open the first product details
    And I set the test data quantity and add the product to the cart
    And I view the cart from the popup
    Then the cart shows the "blueTop" product with the test data quantity

  @SEVERITY=critical
  Scenario: TC17 - Remove Products From Cart
    Given I am on the home page
    When I add the "blueTop" product to the cart
    And I view the cart from the popup
    Then the cart page is displayed
    When I remove the "blueTop" product from the cart
    Then the cart is empty

  @SEVERITY=critical
  Scenario: TC20 - Search Products and Verify Cart After Login
    Given a registered user exists
    And I am on the home page
    When I open the Products page
    And I search for the test data search term
    Then the searched products section is visible
    And the search results contain the searched product
    When I add the first search result to the cart
    And I view the cart from the popup
    Then the cart contains the added product
    When I go to the login page
    And I log in with the user credentials
    Then I am logged in as the user
    When I open the cart page
    Then the cart contains the added product

  @SEVERITY=normal
  Scenario: TC22 - Add to cart from Recommended items
    Given I am on the home page
    When I scroll down to the footer
    Then the recommended items section is visible
    When I add the first recommended item to the cart
    And I view the cart from the popup
    Then the cart contains the added product
