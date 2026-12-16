Feature: Products
  As a shopper
  I want to browse and search products
  So that I can find what I want to buy

  @SEVERITY=critical
  Scenario: TC08 - Verify All Products and product detail page
    Given I am on the home page
    When I open the Products page
    Then the all products list is visible
    When I open the first product details
    Then the details of the "blueTop" product are displayed

  @SEVERITY=critical
  Scenario: TC09 - Search Product
    Given I am on the home page
    When I open the Products page
    Then the all products list is visible
    When I search for the test data search term
    Then the searched products section is visible
    And the search results contain the searched product

  @SEVERITY=normal
  Scenario: TC18 - View Category Products
    Given I am on the home page
    Then the category sidebar is visible
    And every category from the test data opens with the expected title

  @SEVERITY=normal
  Scenario: TC19 - View and Cart Brand Products
    Given I am on the home page
    When I open the Products page
    Then the brands sidebar is visible
    And every brand from the test data opens its products page

  @SEVERITY=normal
  Scenario: TC21 - Add review on product
    Given I am on the home page
    When I open the Products page
    Then the all products list is visible
    When I open the first product details
    Then the write your review section is visible
    When I submit the review from the test data
    Then the review thank you message is shown
