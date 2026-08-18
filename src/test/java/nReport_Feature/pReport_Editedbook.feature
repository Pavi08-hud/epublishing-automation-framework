@EditedEditedBookVancouverRef @overallreference @hookoverallreference 
Feature: EditedBook Reference Text Input
 
 Scenario: Validate reference entry using formatted reference text
    
    Given the user is on the reference input page and user selects the "Reference Text" option then user enters a EditedBook formatted reference string and clicks on the Next button.
    And In Edited-book Reference, Add the datas in issue and doi field Check the preview whether all the tag details are display correctly
    Then In Edited-book Reference, Once all necessary data has been entered, the user should  be allowed to save the updated reference then check reference is saved.