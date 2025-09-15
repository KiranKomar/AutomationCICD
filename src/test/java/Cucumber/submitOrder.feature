@Tag
Feature:Purchase the order from ecommerce

Background:
Given I landed on landin page



@Tag2
  Scenario Outline: Postitve testing of submitting the order
    Given Logged in with <Email> and <Password>
    When i added the <Product name>
    And check out with <Product name> and submit the order
    Then "Thankyou for the order." successmessage is displayed

    Examples:
      | Email   				| Password   | Product name
      | kiranskylp1@gmail.com   | Abcd@1234  | IPHONE 13 PRO
  