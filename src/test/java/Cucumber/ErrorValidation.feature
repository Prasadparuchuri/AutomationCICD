@tag
Feature: Error validation
  To verify that the user sees an error message when entering invalid login credentials.

  @ErrorValidation
  Scenario Outline: Verify error message for invalid login credentials
    Given I landed on Ecommerce login page
    When I log in with username <name> and password <password>
    Then "Incorrect email or password." message is displayed

    Examples:
      | name               | password |
      | prasad183@gmail.com| RGGG@22  |
