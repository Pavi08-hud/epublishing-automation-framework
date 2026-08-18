@commonpoints 
Feature: Verify that the insert link

  Scenario: Verify that the insert link feature
  
  Given  Verify that the insertURL button is clickable
  Then  The URL field is clickable and close the process in mid of the action.
  Then  Verify that the user can insert the URL
  
  Scenario: Verify that the insert link feature negative scenario
  
  Given  The user does not enter a URL,an error message should be displayed indicating that the URL is required.
  Then  The user enters an invalid URL,an error message should be displayed indicating that the URL is invalid.
  Then  The user does not enter a Link Name,an error message should be displayed indicating that the Link Name is required.
   