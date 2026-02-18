Feature: Govmint Application Demo
  Scenario: Login Should be Done
    Given User should navigate to the application
    And   User clicks on the login button
    And   User enter the username as karunakarans@grhombus.com
    And   User enter the passwrod as Karuna@2003
    When  User clicks the login button
    Then  Login should be success