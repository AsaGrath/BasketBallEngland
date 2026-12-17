Feature: BasketBallEngland

  Scenario: Create account
    Given I have a new chrome window
    Given I navigate to url "file:///C:/Testautomation/Register/Register.html"
    When I enter "01011990" in the field dateOfBirth
    When I enter "John" in the field firstName
    When I enter "Doe" in the field lastName
    When I enter "johndoe@mail.com" in the field email
    When I enter "johndoe@mail.com" in the field confirmEmail
    When I enter "Abcd123!" in the field password
    When I enter "Abcd123!" in the field confirmPassword
    When I click in the box Terms and Conditions
    When I click in the box age over eighteen
    When I click in the box Code of Ethics and Conduct
    When I click in the box Confirm and Join
    Then I am on the page with title "Basketball England Members Area"

  Scenario: Create account - missing last name
    Given I have a new chrome window
    Given I navigate to url "file:///C:/Testautomation/Register/Register.html"
    When I enter "01011990" in the field dateOfBirth
    When I enter "John" in the field firstName
   # When I enter "" in the field lastName
    When I enter "johndoe@mail.com" in the field email
    When I enter "johndoe@mail.com" in the field confirmEmail
    When I enter "Abcd123!" in the field password
    When I enter "Abcd123!" in the field confirmPassword
    When I click in the box Terms and Conditions
    When I click in the box age over eighteen
    When I click in the box Code of Ethics and Conduct
    When I click in the box Confirm and Join
    Then I get a message "Last Name is required"

  Scenario: Create account - password not matching
    Given I have a new chrome window
    Given I navigate to url "file:///C:/Testautomation/Register/Register.html"
    When I enter "01011990" in the field dateOfBirth
    When I enter "John" in the field firstName
    When I enter "" in the field lastName
    When I enter "johndoe@mail.com" in the field email
    When I enter "johndoe@mail.com" in the field confirmEmail
    When I enter "Abcd123!" in the field password
    When I enter "Abcd123?" in the field confirmPassword
    When I click in the box Terms and Conditions
    When I click in the box age over eighteen
    When I click in the box Code of Ethics and Conduct
    When I click in the box Confirm and Join
    Then I get a error message "Password did not match"

  Scenario: Create account - terms and conditions not approved
    Given I have a new chrome window
    Given I navigate to url "file:///C:/Testautomation/Register/Register.html"
    When I enter "01011990" in the field dateOfBirth
    When I enter "John" in the field firstName
    When I enter "" in the field lastName
    When I enter "johndoe@mail.com" in the field email
    When I enter "johndoe@mail.com" in the field confirmEmail
    When I enter "Abcd123!" in the field password
    When I enter "Abcd123!" in the field confirmPassword
    #When I click in the box Terms and Conditions
    When I click in the box age over eighteen
    When I click in the box Code of Ethics and Conduct
    When I click in the box Confirm and Join
    Then I get a faulty message "You must confirm that you have read and accepted our Terms and Conditions"


  Scenario Outline: Create account - missing details
    Given I have started <browser> and go to url "file:///C:/Testautomation/Register/Register.html"
    Given I enter date "01011990" in the field date of birth
    When I enter <firstName> and <lastName> in the fields name
    When I enter <email> and <confirmEmail>
   # When I enter <confirmEmail> in the field confirmEmail
    When I enter <password> in the field password
    When I enter <confirmPassword> in the field confirmPassword
    When I click in the box Terms and Conditions
    When I click in the box age over eighteen
    When I click in the box Code of Ethics and Conduct
    When I click in the box Confirm and Join
    Then I am on the page with title "Basketball England Members Area"

    Examples:
      | browser  | firstName | lastName | email              | confirmEmail       | password   | confirmPassword |
      | "Chrome" | "John"    | "Doe"    | "johndoe@mail.com" | "johndoe@mail.com" | "Abcd123!" | "Abcd123!"      |