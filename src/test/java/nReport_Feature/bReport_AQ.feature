@commonpoints @author
Feature: Verify that the Author Queries

  Scenario: Verify that the Author Queries feature
    
    Given the user clicks inside the comment box,the user should be able to type or edit the comment text,
    And the changes should be saved or updated after clicking outside or pressing a save/submit action.
    When the user clicks the Resolve button,the AQ should be marked as resolved
    When the user clicks the attachment icon and uploads a valid file,
    Then the file should be listed
    And the attachment should be accessible for viewing or downloading.
    When the user clicks on the Resolve button for each AQ one by one