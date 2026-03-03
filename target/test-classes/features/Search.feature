Feature: Search fuctionality

  Scenario: User seacrh for valid product
    Given User opens the application
    When User enter valid product "HP" into search box field
    And User clicks on search button
    Then User should get valid product display in search results

  Scenario: User Searches invalid product
    Given User opens the application
    When User enters invalid product "honda" into search field
    And User clicks on search button
    Then User should get a massage about the no product matching

  Scenario: User searches without any product
    Given User opens the application
    When User dont enter any product name into search box field
    And User clicks on search button
    Then User should get a massage about the no product matching
