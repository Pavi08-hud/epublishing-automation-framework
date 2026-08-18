@commonpoints @equation
Feature: Equation Management via Side Panel

  Scenario: Equation Management via Side Panel verify the feature 
  
    Given the user opens a document with equations all equations should be listed in the side panel
    When the user clicks an equation in the side panel the corresponding equation in the body should be highlighted
    Given the document contains equation citations all citations should be listed in the side panel
    When the user clicks on a citation in the side panel the editor should scroll to the corresponding citation in the body matter
    When the user clicks the edit button for an equation in the side panel the equation editor should open with the selected equation loaded
    When the user modifies an equation using the editor the updated equation should reflect in the body matter and side panel
    When the user adds a citation for an equation the citation should appear in the citation list of the side panel
    When the user deletes a citation it should no longer appear in the side panel and the body matter
   