Feature: BasketBallEngland

  Scenario: Create account
    Given I am on the registration page
    When I enter registration details
    And i confirm the registration
    Then the account is created