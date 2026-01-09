Feature: User login
  As a registered user
  I want to login
  So that I can access my dashboard and orders

  Scenario Outline: Successful login with valid credentials
    Given user logs in using "<username>" and "<password>"
    When user submits the login form
    Then user is taken to the account dashboard
    And login success message is displayed

    Examples:
      | username           | password |
      | jean64@gmail.com   | 12345    |
