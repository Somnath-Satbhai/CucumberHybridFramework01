Feature: Registeration Fuctionality

  Scenario: User create a account only with mandatory filed
    Given User navigates to Register account page
    When User enters the details into below fileds
      | firstName | Somnath     |
      | lastName  | Satbhai     |
      | telephone | 9730936197  |
      | password  | Somnath7057 |
    And User selects privacy policy
    And User click on continue button
    Then User accound should get created successfully

  Scenario: User create a account only with all filed
    Given User navigates to Register account page
    When User enters the details into below fileds
      | firstName | Somnath     |
      | lastName  | Satbhai     |
      | telephone | 9730936197  |
      | password  | Somnath7057 |
    And User selects yes for news latters
    And User selects privacy policy
    And User click on continue button
    Then User accound should get created successfully

  Scenario: User create duplicate account
    Given User navigates to Register account page
    When User enters the details into below fileds with duplicate email
      | firstName | Somnath                    |
      | lastName  | Satbhai                    |
      | email     | somnathsatbhai31@gmail.com |
      | telephone | 9730936197                 |
      | password  | Somnath7057                |
    And User selects yes for news latters
    And User selects privacy policy
    And User click on continue button
    Then User should get a proper warning about duplicate email

  Scenario: User create account without filling details
    Given User navigates to Register account page
    When User dont enter any details into filed
    And User click on continue button
    Then should get warrning massages for every mandatory field
