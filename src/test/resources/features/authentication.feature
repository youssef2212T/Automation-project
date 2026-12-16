Feature: Authentication
  As a visitor of AutomationExercise
  I want to register, log in and log out
  So that I can use my own account

  @SEVERITY=blocker
  Scenario: TC01 - Register User
    Given a new user with unique details
    And I am on the home page
    When I go to the login page
    Then the new user signup section is visible
    When I start the signup with the user name and email
    Then the account information form is visible
    When I fill in the account information
    Then the address information form is visible
    When I fill in the address information and create the account
    Then the account created message is shown
    When I click continue on the account page
    Then I am logged in as the user
    When I delete the account
    Then the account deleted message is shown

  @SEVERITY=blocker
  Scenario: TC02 - Login User with correct email and password
    Given a registered user exists
    And I am on the home page
    When I go to the login page
    Then the login form is visible
    When I log in with the user credentials
    Then I am logged in as the user

  @SEVERITY=critical
  Scenario: TC03 - Login User with incorrect email and password
    Given I am on the home page
    When I go to the login page
    Then the login form is visible
    When I log in with invalid credentials
    Then an invalid login error message is shown

  @SEVERITY=critical
  Scenario: TC04 - Logout User
    Given a registered user exists
    And I am on the home page
    When I go to the login page
    Then the login form is visible
    When I log in with the user credentials
    Then I am logged in as the user
    When I log out
    Then I am on the login page

  @SEVERITY=critical
  Scenario: TC05 - Register User with existing email
    Given a registered user exists
    And I am on the home page
    When I go to the login page
    Then the new user signup section is visible
    When I try to sign up with the user name and email
    Then an email already exists error message is shown
