@commonpoints @figure
 Feature: Figure Management via Side Panel

  Scenario: Figure Management via Side Panel verifies the feature

    Given the user opens a document with figures all figures should be listed in the side panel
    When the user clicks a figure in the side panel the corresponding figure in the body should be highlighted
    Given the document contains figure citations all citations should be listed in the side panel
    When the user clicks on a figure citation in the side panel the editor should scroll to the corresponding figure citation in the body matter
    When the user modifies a  using the editor the updated figure should reflect in the body matter and side panel
    When the user adds a figure citation for a figure the citation should appear in the figure citation list of the side panel
    When the user deletes a figure citation it should no longer appear in the side panel and the body matter