Feature: User Authentication on AutomationExercise

  As a user
  I want to signup and login
  So that I can access my account

  Background:
    Given user opens the website
    And user navigates to signup page

  # --------------------
  # Signup Scenarios
  # --------------------

  @smoke @signup
  Scenario: Signup with valid details
    When user enters valid signup name and email
    Then signup account information page should be displayed

  @regression @signup
  Scenario: Signup with already registered email
    When user enters existing signup email
    Then error message "Email Address already exist!" should be displayed

  @regression @signup
  Scenario: Signup with blank fields
    When user clicks signup without entering data
    Then validation message should be displayed

  # --------------------
  # Login Scenarios
  # --------------------

  @smoke @login
  Scenario: Login with valid credentials
    When user enters valid login email and password
    Then user should be logged in successfully

  @regression @login
  Scenario: Login with invalid password
    When user enters valid email and invalid password
    Then error message "Your email or password is incorrect!" should be displayed

  @regression @login
  Scenario: Login with unregistered email
    When user enters unregistered email and password
    Then error message "Your email or password is incorrect!" should be displayed

  @regression @login
  Scenario: Login with blank credentials
    When user clicks login without entering credentials
    Then validation message should be displayed