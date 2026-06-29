@frames @regression
Feature: DemoQA Frames
  This feature demonstrates switching into iframes, validating iframe content, and switching back to the parent page.

  Scenario: Read heading from first frame
    Given user is on DemoQA frames page
    When user reads heading from frame one
    Then frame one heading should be "This is a sample page"

  Scenario: Read heading from second frame
    Given user is on DemoQA frames page
    When user reads heading from frame two
    Then frame two heading should be "This is a sample page"
