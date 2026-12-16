@smoke
Feature: Login Orange Feature

  Background: Open login page
    Given the user opens "url.orange"

  @login
  Scenario: Login successfully
    When the user inputs "Admin" into "username field" on login page
    And the user inputs "admin123" into "password field" on login page
    And the user "clicks" on "login" "button" on login page
    Then the user is redirected to "dashboard page"

  Scenario: Login successfully 1
    When the user inputs "Admin" into "username field" on login page
    And the user inputs "admin" into "password field" on login page
    And the user "clicks" on "login" "button" on login page
    Then the user is redirected to "dashboard page"