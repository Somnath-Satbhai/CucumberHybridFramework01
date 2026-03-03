Feature: Login fuctionality

  Scenario Outline: Login with valid credentials
    Given User navigates to login page
    When User enteres valid email address <username> into email field
    And User enters password <password> into password filed
    And User clicks on login button
    Then User should get successfuly logged in

    Examples:
      | username                   | password    |
      | somnathsatbhai31@gmail.com | Somnath7057 |
      | somnathsatbhai31@gmail.com | Somnath7057 |
      | somnathsatbhai31@gmail.com | Somnath7057 |

  Scenario: Login with invalid credentials
    Given User navigates to login page
    When User enteres invalid email into email field
    And User enteres invalid password "23456789765432" into password filed
    And User clicks on login button
    Then User should get proper warning massage about credentials mismatch

  Scenario: Login with valid email and invalid password
    Given User navigates to login page
    When User enteres valid email address "somnathsatbhai31@gmail.com" into email field
    And User enteres invalid password "23456789765432" into password filed
    And User clicks on login button
    Then User should get proper warning massage about credentials mismatch

  Scenario: Login with Invalid email and valid password
    Given User navigates to login page
    When User enteres invalid email into email field
    And User enteres invalid password "23456789765432" into password filed
    And User clicks on login button
    Then User should get proper warning massage about credentials mismatch

  Scenario: Login without providing credentials
    Given User navigates to login page
    When User dont enter email address into email field
    And User dont enter password into password field
    And User clicks on login button
    Then User should get proper warning massage about credentials mismatch
