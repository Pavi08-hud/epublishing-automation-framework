@comment @commonpoints
Feature: Verify the comment feature in the panel

Scenario: Verify that comments are properly displayed and manageable in the panel

Given a comment is added and reflected in the panel  
Then the user can edit the comment through the panel  
And the deleted comment is no longer visible in the panel
Then Warning message shown correctly