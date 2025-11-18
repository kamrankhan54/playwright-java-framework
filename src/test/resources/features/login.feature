Feature: Login
  As a registered user
  I want to log into Domtree
  So that I can access my automation tools

  Scenario: Successful login
    Given I open the Domtree login page
    When I log in with username "domtree-test" and password "domtree-password"
    Then I should see the login success message

  Scenario: Login attempt with valid username and invalid password
    Given I open the Domtree login page
    When I log in with username "domtree-test" and password "wrong-password"
    Then I should see an invalid login error message
