
Feature: User registration
  As a new visitor
  I want to create an account
  So that I can shop and track my orders

  Background:
    Given I'm on the any page on askomdch website
    When I click on account link in navigation bar
    Then User on account page

  Scenario Outline: Successful registration with valid details

    When user enters "<username>" and "<email_address>" with "<password>"
    And user click on register
    Then user should be redirected to the Dashboard page
    And user should see welcome message

    Examples:
    |username|email_address|password|
    |jeanpaul61|jean61@gmail.com|12345|
