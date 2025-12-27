@BrowserSteps
Feature: search

  #successful  scenario
  Scenario: search bdd test
    When user open "https://google.com" page
    Then user should be navigated to "Google" page
    And user enters "bdd test with cucumber and selenium" into "q" field
    And user submits form
    Then user should be navigated to "bdd test with cucumber and selenium - Google Search" page