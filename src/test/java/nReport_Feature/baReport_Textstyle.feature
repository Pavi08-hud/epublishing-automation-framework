@Textstyle @commonpoints
Feature: Verify Bold Text Formatting

  Scenario: verify that the bold icon
    Given Verify bold formatting is applied when a single word is selected and Bold button is clicked.
    When Verify bold formatting is applied when multiple words are selected and Bold button is clicked.
    Then Verify that the keyboard shortcut Ctrl + B applies bold formatting to selected text.
    
  Scenario: verify that the italic icon
    Given Verify italic formatting is applied when a single word is selected and italic button is clicked.
    When Verify italic formatting is applied when multiple words are selected and italic button is clicked.
    Then Verify that the keyboard shortcut Ctrl + i applies bold formatting to selected text.
    
  Scenario: verify that the underline icon
    Given Verify underline formatting is applied when a single word is selected and underline button is clicked.
    When Verify underline formatting is applied when multiple words are selected and underline button is clicked.
    Then Verify that the keyboard shortcut Ctrl + u applies bold formatting to selected text.
    
  Scenario: verify that the subscript icon
    Given Verify subscript formatting is applied when a single word is selected and subscript button is clicked.
    When Verify subscript formatting is applied when multiple words are selected and subscript button is clicked.
    
  Scenario: verify that the superscript icon
    Given Verify superscript formatting is applied when a single word is selected and superscript button is clicked.
    When Verify superscript formatting is applied when multiple words are selected and superscript button is clicked.
    
   Scenario: Uppercase functionality in Author Correction Tool
     Given User is on the author correction tool page and selects the text 
     And Verify the uppercase button is clickable and entered text smallcase should be converted to uppercase and check the chosen uppercase text has been changed to regular text.
     Then Add text "Added" in the inteface and check the inserted text have changed to Uppercase 
     And Inserted text in another format as "vARIABLE" and check these text foemat has changed to uppercase
          
   Scenario: Author Correction Tool's lowercase functionality
       Given The user chooses the text on the author correction tool page. 
       And Check the text scenario "daTA" is working.
       Then Also check this another scenario "LoWERcASE" is working correcting in lowescase 
               
    Scenario: Verify that text can be capitalized in Author Correction Tool
     Given User is on the author correction tool page and enter the text as unique.
     And verify that the text scenario "₭test" is functioning correctly.
      
     Scenario: Verify that the Author Correction Tool allows for smallcaps in text.
     Given The user enters the text as offers while on the author correction tool page.
     And  Check that the Uppercase text has text is transformed to Smallcaps
  

