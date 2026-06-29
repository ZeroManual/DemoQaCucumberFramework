@forms @practice-form @regression
Feature: DemoQA Student Registration Form
  This feature demonstrates handling radio buttons, date fields, autocomplete, file upload, dropdowns, modal validation, and data tables.

  Scenario: Submit a valid student registration form
    Given user is on DemoQA practice form page
    When user submits student registration form
      | firstName | lastName | email                 | gender | mobile     | dateOfBirth | subject | hobby  | picture                                     | address                | state | city  |
      | Shaik     | Sameer   | sameer.demo@email.com | Male   | 9876543210 | 12 Jul 1998 | Maths   | Sports | src/test/resources/testdata/sample-upload.txt | Chennai, Tamil Nadu   | NCR   | Delhi |
    Then student registration confirmation should be displayed
