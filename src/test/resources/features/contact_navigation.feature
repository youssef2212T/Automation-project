Feature: Contact Us and Navigation
  As a visitor
  I want to contact the shop and browse its pages
  So that I can get information

  @SEVERITY=normal
  Scenario: TC06 - Contact Us Form
    Given I am on the home page
    When I open the Contact Us page
    Then the get in touch header is visible
    When I submit the contact form with the test data and an attachment
    Then the contact success message is shown
    When I click the Home button on the contact page
    Then I am back on the home page

  @SEVERITY=minor
  Scenario: TC07 - Verify Test Cases Page
    Given I am on the home page
    When I open the Test Cases page
    Then the Test Cases page is displayed
