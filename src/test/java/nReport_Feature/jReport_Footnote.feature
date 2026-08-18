
  @Footnote @newone
Feature: Footnote Functionality in Author Correction Tool

  Scenario: Footnote Management via Side Panel verifies the feature
 
    Given User opens a document with Footnotes all Footnotes should be listed in the side panel
    When User clicks a Footnote in the side panel the corresponding Footnote in the body should be highlighted
    Given In document contains Footnote citations all citations should be listed in the side panel
    When User clicks on a Footnote citation in the side panel the editor should scroll to the corresponding Footnote citation in the body matter
    When User modifies a  using the editor the updated Footnote should reflect in the body matter and side panel
    When User adds a Footnote citation for a Footnote the citation should appear in the Footnote citation list of the side panel
    When User deletes a Footnote citation it should no longer appear in the side panel and the body matter
