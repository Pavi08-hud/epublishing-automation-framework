@commonpoints @table
Feature: Table Functionality in Author Correction Tool
 
  Scenario: Table Management via Side Panel verifies the feature
 
    Given User opens a document with Tables all Tables should be listed in the side panel
    When User clicks a Table in the side panel the corresponding Table in the body should be highlighted
    Given In document contains Table citations all citations should be listed in the side panel
    When User clicks on a Table citation in the side panel the editor should scroll to the corresponding Table citation in the body matter
    When User modifies a  using the editor the updated Table should reflect in the body matter and side panel
    When User adds a Table citation for a Table the citation should appear in the Table citation list of the side panel
    When User deletes a Table citation it should no longer appear in the side panel and the body matter
    

  