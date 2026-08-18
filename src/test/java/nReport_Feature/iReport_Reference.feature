@commonpoints @reference @ref
Feature: Reference Functionality in Author Correction Tool

  Scenario: Reference Management via Side Panel verifies the feature
 
    Given User opens a document with References all References should be listed in the side panel
    When User clicks a Reference in the side panel the corresponding Reference in the body should be highlighted
    Given In document contains Reference citations all citations should be listed in the side panel
    When User clicks on a Reference citation in the side panel the editor should scroll to the corresponding Reference citation in the body matter
    When User modifies a  using the editor the updated Reference should reflect in the body matter and side panel
    When User adds a Reference citation for a Reference the citation should appear in the Reference citation list of the side panel
    When User deletes a Reference citation it should no longer appear in the side panel and the body matter
    
    
