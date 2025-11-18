Feature: API Login

  Scenario: Login attempt with correct username and incorrect password
    Given I have a valid username and an invalid password
    When I send the login API request
    Then the API should return invalid credential response
