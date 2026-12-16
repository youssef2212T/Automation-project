Feature: Checkout and Orders
  As a shopper
  I want to place orders
  So that I receive the products I bought

  @SEVERITY=blocker
  Scenario: TC14 - Place Order: Register while Checkout
    Given a new user with unique details
    And I am on the home page
    When I add the "blueTop" product to the cart
    And I view the cart from the popup
    Then the cart page is displayed
    When I proceed to checkout as a guest
    And I choose register or login in the popup
    And I register the user through the signup form
    Then I am logged in as the user
    When I open the cart page
    Then the cart page is displayed
    When I proceed to checkout
    Then the checkout page shows the address details and order review
    When I place the order and pay with the test card
    Then the order confirmation message is shown
    When I delete the account
    Then the account deleted message is shown

  @SEVERITY=blocker
  Scenario: TC15 - Place Order: Register before Checkout
    Given a new user with unique details
    And I am on the home page
    When I go to the login page
    And I register the user through the signup form
    Then I am logged in as the user
    When I add the "blueTop" product to the cart
    And I view the cart from the popup
    Then the cart page is displayed
    When I proceed to checkout
    Then the checkout page shows the address details and order review
    When I place the order and pay with the test card
    Then the order confirmation message is shown
    When I delete the account
    Then the account deleted message is shown

  @SEVERITY=blocker
  Scenario: TC16 - Place Order: Login before Checkout
    Given a registered user exists
    And I am on the home page
    When I go to the login page
    Then the login form is visible
    When I log in with the user credentials
    Then I am logged in as the user
    When I add the "blueTop" product to the cart
    And I view the cart from the popup
    Then the cart page is displayed
    When I proceed to checkout
    Then the checkout page shows the address details and order review
    When I place the order and pay with the test card
    Then the order confirmation message is shown
    When I delete the account
    Then the account deleted message is shown

  @SEVERITY=critical
  Scenario: TC23 - Verify address details in checkout page
    Given a new user with unique details
    And I am on the home page
    When I go to the login page
    And I register the user through the signup form
    Then I am logged in as the user
    When I add the "blueTop" product to the cart
    And I view the cart from the popup
    Then the cart page is displayed
    When I proceed to checkout
    Then the checkout page shows the address details and order review
    And the delivery and billing addresses match the user registration details
    When I delete the account
    Then the account deleted message is shown

  @SEVERITY=normal
  Scenario: TC24 - Download Invoice after purchase order
    Given a registered user exists
    And I am on the home page
    When I go to the login page
    And I log in with the user credentials
    Then I am logged in as the user
    When I add the "blueTop" product to the cart
    And I view the cart from the popup
    Then the cart page is displayed
    When I proceed to checkout
    Then the checkout page shows the address details and order review
    When I place the order and pay with the test card
    Then the order confirmation message is shown
    When I download the invoice
    Then the invoice file is downloaded
    When I click continue on the order page
    Then I am back on the home page
