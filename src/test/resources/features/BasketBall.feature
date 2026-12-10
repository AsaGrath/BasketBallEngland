Feature: BasketBallEngland

  Scenario: Create account
    Given I have a new chrome window
    Given I navigate to "file:///C:/Testautomation/Register/Register.html"
    When I enter registration details
    Then I am on the page with title "Basketball England Members Area"