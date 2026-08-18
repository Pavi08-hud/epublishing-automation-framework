@commonpoints
Feature: Verify that the Zoomin and Zoomout

  Scenario: Verify that the Zoom In, Zoom Out, and Neutral buttons work as expected
  
     Given the user clicks the Zoom In button,the content should scale up zoom in appropriately.
     When the user clicks the Zoom Out button,the content should scale down zoom out appropriately.
     When the user clicks the Neutral button, the zoom level should reset to the default/original scale.
     And all zoom actions should update the zoom level indicator.