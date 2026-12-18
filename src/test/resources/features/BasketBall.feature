Feature: BasketBallEngland

  Scenario: Create account
    Given I have started "Chrome" and go to url "file:///C:/Testautomation/Register/Register.html"
    Given I enter date "01011990" in the field date of birth
    When I enter "John" and "Doe" in the fields name
    When I enter "johndoe@mail.com" and "johndoe@mail.com" in the fields email
    When I enter "Abcd123!" and "Abcd123!" in the fields password
    When I have clicked in the boxes "clicked" "clicked" and "clicked"
    When I click in the box Confirm and Join
    Then I am on the page with title "Basketball England Members Area"
    #Then I confirm the text "THANK YOU FOR CREATING AN ACCOUNT WITH BASKETBALL ENGLAND" on the page


  Scenario Outline: Create account - missing details
    Given I have started <browser> and go to url "file:///C:/Testautomation/Register/Register.html"
    Given I enter date "01011990" in the field date of birth
    When I enter <firstName> and <lastName> in the fields name
    When I enter <email> and <confirmEmail> in the fields email
    When I enter <password> and <confirmPassword> in the fields password
    When I have clicked in the boxes <terms> <age> and <codeOfEthics>
    When I click in the box Confirm and Join
    Then the <field> displays the error <message>

    Examples:
      | browser  | firstName | lastName | email              | confirmEmail       | password   | confirmPassword | terms        | age       | codeOfEthics | field             | message                                                                     |
      | "Chrome" | "John"    | "Doe"    | "johndoe@mail.com" | "johndoe@mail.com" | "Abcd123!" | "Abcd123?"      | "Clicked"    | "clicked" | "clicked"    | "ConfirmPassword" | "Password did not match"                                                    |
      | "Chrome" | "John"    | "Doe"    | "johndoe@mail.com" | "johndoe@mail.com" | "Abcd123!" | "Abcd123!"      | "notClicked" | "clicked" | "clicked"    | "TermsAccept"     | "You must confirm that you have read and accepted our Terms and Conditions" |
      | "Chrome" | "John"    | ""       | "johndoe@mail.com" | "johndoe@mail.com" | "Abcd123!" | "Abcd123!"      | "Clicked"    | "clicked" | "clicked"    | "Surname"         | "Last Name is required"                                                     |
      | "Edge"   | "John"    | "Doe"    | "johndoe@mail.com" | "johndoe@mail.com" | "Abcd123!" | "Abcd123?"      | "Clicked"    | "clicked" | "clicked"    | "ConfirmPassword" | "Password did not match"                                                    |
      | "Edge"   | "John"    | "Doe"    | "johndoe@mail.com" | "johndoe@mail.com" | "Abcd123!" | "Abcd123!"      | "notClicked" | "clicked" | "clicked"    | "TermsAccept"     | "You must confirm that you have read and accepted our Terms and Conditions" |
      | "Edge"   | "John"    | ""       | "johndoe@mail.com" | "johndoe@mail.com" | "Abcd123!" | "Abcd123!"      | "Clicked"    | "clicked" | "clicked"    | "Surname"         | "Last Name is required"                                                     |
