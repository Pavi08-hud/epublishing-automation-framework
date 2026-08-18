@commonpoints @error 

Feature: Verify that the Edit History Panel – Timestamp, Edited Text, and Reject Option

   Scenario: Verify that the edit history displays correct
   
   Given  Verify that the user has made changes to the content,the timestamp should match the actual edit time
   Then Verify that the user has edited content,the changes should be clearly marked
   Then there is an edit shown in the Edit History panel,the user clicks the Reject Change button.
   And the content should reflect the original text.