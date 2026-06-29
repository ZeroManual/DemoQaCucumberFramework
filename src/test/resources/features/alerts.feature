@alerts @regression
Feature: DemoQA Alerts
  This feature demonstrates normal alerts, delayed alerts, confirm boxes, prompt boxes, and explicit alert waits.

  @smoke
  Scenario: Handle normal browser alert
    Given user is on DemoQA alerts page
    When user accepts the normal alert
    Then normal alert should be handled successfully

  Scenario: Handle delayed browser alert
    Given user is on DemoQA alerts page
    When user accepts the delayed alert
    Then delayed alert should be handled successfully

  Scenario: Handle confirm browser alert
    Given user is on DemoQA alerts page
    When user accepts the confirm alert
    Then confirm alert result should show acceptance

  Scenario: Handle prompt browser alert
    Given user is on DemoQA alerts page
    When user submits prompt text "Senior Automation Engineer"
    Then prompt result should contain submitted text
