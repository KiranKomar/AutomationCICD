
@Tag
Feature:Purchase ErrorValidation


@Tag2
  Scenario Outline: Negetive testing of the login
    Given Landed on ecomerce page
    When Logged in with <Email> and <Password>
   
 Then "Incorrect email or password" message is displayed

    Examples:
      | Email   				| Password   | 
      | kiranskylp1@mail.com   | Abcd@1234  |
      