@commonpoints
Feature: Verify that the toolbar funcnality working properly

    Scenario: Verify that clean view functionality text can be found
    Given Verify that the clean view is enabled in the toolbar
 
  
    Scenario: Verify that special characters can be inserted
    Given Check the special character is enabled is on the author correction tool page

    
    Scenario: Confirm that the text for the search and replace view feature is present.   
    Given Move to the author correction tool page and click find button
    
    @validatereference  @error @ref
    Scenario: Verify that the validate reference.    
    Given Verify that the validate reference working properly.

    @Spellcheck @newone 
    Scenario: Enable spellcheck and correct misspelled word
    Given User inserts misspelled text into the editor and User enables spellcheck from the dropdown
    When User clicks on a suggestion to correct the word then the word should be corrected and not underlined






