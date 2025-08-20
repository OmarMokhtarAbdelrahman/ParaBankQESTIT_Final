Feature: Account Creation
  As a user , I wan to create an account so that I can access the system.

  Scenario: Successful Account Creation
    Given I logged in the website
    And I go to create account page
    When I fill in the account creation form with valid details
    Then my account should be created successfully
