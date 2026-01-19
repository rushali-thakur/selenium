@tag
  Feature: Purchase the order from Ecommerce Website
    I want to use this template for my feature file

    Background:
    Given I landed on Ecommerce page
  @Regression
  Scenario Outline: Positive Test of Submitting the order
    Given Logged in with username <name> and password <password>
    When I add product <productName> to cart
    And Checkout <productName> and submit the order
    Then "Thankyou for the order." message is displayed on ConfirmationPage

    Examples:
      | name                        | password        | productName     |
      | rushalithakur0522@gmail.com | 123456789       | ZARA COAT 3     |