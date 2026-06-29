@windows @regression
Feature: DemoQA Browser Windows
  This feature demonstrates handling new tabs/windows and switching WebDriver context safely.

  Scenario: Open new tab and validate heading
    Given user is on DemoQA browser windows page
    When user opens a new tab and reads sample heading
    Then new tab heading should be "This is a sample page"
