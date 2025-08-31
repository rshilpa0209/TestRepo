Feature: Login

  Scenario: login to the application
    Given open Login page
    When user enters username
    And user enters password
    And user clicks login
    Then user should be logged in