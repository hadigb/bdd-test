@BrowserSteps
Feature: sample selenium test

  #successful  scenario
  Scenario: open welcome page
    When user open "http://localhost:8080" page
    Then user should be navigated to "BDD Test" page
    And user should see text "Welcome To Bdd Test Server!"