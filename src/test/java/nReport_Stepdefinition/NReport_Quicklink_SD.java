package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import nReport_Action.NReport_Quicklink_Action;
import nReport_Utility.NReport_Runner;

public class NReport_Quicklink_SD extends NReport_Runner{

	NReport_Quicklink_Action NReport_Quicklink_Actionobj=new NReport_Quicklink_Action();

	@Given("Click the quick link in the panel on the left.")
	public void click_the_quick_link_in_the_panel_on_the_left() throws InterruptedException, IOException {
		NReport_Quicklink_Actionobj.QuicklinkLeft();	
	}


	@Given("Choose all of the Heading level quick links in the left panel, then confirm that the matching quick link will redirect us to the interface.")
	public void choose_all_of_the_heading_level_quick_links_in_the_left_panel_then_confirm_that_the_matching_quick_link_will_redirect_us_to_the_interface() throws InterruptedException, IOException {
		NReport_Quicklink_Actionobj.AllLevels();
	}
}
