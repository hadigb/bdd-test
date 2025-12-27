Feature: sample api call

  #successful  scenario
  Scenario: general api service call
    Given user has valid token
    When client sends GET request to /health
    And with header Param
      | key1   | key2   |
      | value1 | value2 |
    And with query Param
      | key1   | key2   |
      | value1 | value2 |
    And with body Param
      | key1     | key2   |
      | value1   | value2 |
      | value1.2 |        |
    And send request
    Then the request is SUCCESSFUL
    And response body contains code 0
    And response body contains message "REQUEST_PROCESSED_SUCCESSFULLY"

  Scenario: general api service call
    Given client has valid token
    When Client Want To get Health Check
    Then the request is SUCCESSFUL
    And response body contains code 0
    And response body contains message "REQUEST_PROCESSED_SUCCESSFULLY"