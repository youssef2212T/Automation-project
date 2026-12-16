Feature: Subscription and Scrolling
  As a visitor
  I want to subscribe to the newsletter and move around long pages
  So that I stay informed and can navigate easily

  @SEVERITY=normal
  Scenario: TC10 - Verify Subscription in home page
    Given I am on the home page
    When I scroll down to the footer
    Then the subscription section is visible
    When I subscribe with the test data email
    Then the subscription success message is shown

  @SEVERITY=normal
  Scenario: TC11 - Verify Subscription in Cart page
    Given I am on the home page
    When I open the cart page
    And I scroll down to the footer
    Then the subscription section is visible
    When I subscribe with the test data email
    Then the subscription success message is shown

  @SEVERITY=minor
  Scenario: TC25 - Verify Scroll Up using Arrow button and Scroll Down functionality
    Given I am on the home page
    When I scroll down to the footer
    Then the subscription section is visible
    When I click the scroll up arrow
    Then the page is back at the top with the slider headline visible

  @SEVERITY=minor
  Scenario: TC26 - Verify Scroll Up without Arrow button and Scroll Down functionality
    Given I am on the home page
    When I scroll down to the footer
    Then the subscription section is visible
    When I scroll up without the arrow button
    Then the page is back at the top with the slider headline visible
