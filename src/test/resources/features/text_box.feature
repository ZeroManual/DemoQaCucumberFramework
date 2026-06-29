@elements @textbox @smoke
Feature: DemoQA Text Box
  As a learner practicing Cucumber BDD
  I want to automate a simple form first
  So that I understand feature files, step definitions, page objects, and assertions

  Scenario: Submit valid text box details
    Given user is on DemoQA text box page
    When user submits text box details
      | fullName     | email                 | currentAddress       | permanentAddress        |
      | Shaik Sameer | sameer.demo@email.com | Rajaji Nagar, India  | Madanapalle, AP, India  |
    Then submitted text box output should contain all entered details
