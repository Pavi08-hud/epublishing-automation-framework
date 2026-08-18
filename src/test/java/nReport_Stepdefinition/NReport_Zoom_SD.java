package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import nReport_Action.NReport_Zoom_Action;

public class NReport_Zoom_SD {

	NReport_Zoom_Action NReport_Zoom_Actionobj=new NReport_Zoom_Action();
	
	@Given("the user clicks the Zoom In button,the content should scale up zoom in appropriately.")
	public void the_user_clicks_the_zoom_in_button_the_content_should_scale_up_zoom_in_appropriately() throws IOException {
	    
		NReport_Zoom_Actionobj.zoomin();
	}

	@When("the user clicks the Zoom Out button,the content should scale down zoom out appropriately.")
	public void the_user_clicks_the_zoom_out_button_the_content_should_scale_down_zoom_out_appropriately() throws IOException {
	    
		NReport_Zoom_Actionobj.Zoomout();
	}

	@When("the user clicks the Neutral button, the zoom level should reset to the default\\/original scale.")
	public void the_user_clicks_the_neutral_button_the_zoom_level_should_reset_to_the_default_original_scale() throws IOException {
		NReport_Zoom_Actionobj.zoomneutral();
	    
	}

	@When("all zoom actions should update the zoom level indicator.")
	public void all_zoom_actions_should_update_the_zoom_level_indicator() {
	    
	    
	}

}
