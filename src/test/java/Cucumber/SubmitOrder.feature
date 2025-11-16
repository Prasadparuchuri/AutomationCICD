@purchase
Feature: Purchase the order from Ecommerce Website
  I want to validate successful order submission

  Background:
    Given I landed on Ecommerce Page

  @Regression
  Scenario Outline: Positive test of submitting the order
    Given logged in with username "<name>" and password "<password>"
    When I add product "<productName>" to cart
    And checkout "<productName>" and submit the order
    Then "THANK YOU FOR THE ORDER" message is displayed on confirmation page

    Examples:
      | name               | password     | productName  |
      | prasad183@gmail.com| Rgukt@161183 | ADIDAS ORIGINAL|
