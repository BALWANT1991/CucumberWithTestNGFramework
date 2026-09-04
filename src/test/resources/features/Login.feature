@smoke
Feature: Sauce Demo login

  Background: 
    Given I am on the login page

  Scenario Outline: Login with CSV data
    When I login with "<username>" and "<password>"
    Then I should see "<valid>" login result

    Examples: 
      | username       | password       | valid       |
      | <csv:username> | <csv:password> | <csv:valid> |
