package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import nReport_Action.NReport_AQ_Action;

public class NReport_AQ_SD {
	
	NReport_AQ_Action NReport_AQ_Actionobj=new NReport_AQ_Action();
	
	@Given("the user clicks inside the comment box,the user should be able to type or edit the comment text,")
	public void the_user_clicks_inside_the_comment_box_the_user_should_be_able_to_type_or_edit_the_comment_text() throws InterruptedException, IOException {
		NReport_AQ_Actionobj.AQresolve();
	    
	}

	@Given("the changes should be saved or updated after clicking outside or pressing a save\\/submit action.")
	public void the_changes_should_be_saved_or_updated_after_clicking_outside_or_pressing_a_save_submit_action() {
	    
	    
	}

	@When("the user clicks the Resolve button,the AQ should be marked as resolved")
	public void the_user_clicks_the_resolve_button_the_aq_should_be_marked_as_resolved() {
	    
	    
	}

	@When("the user clicks the attachment icon and uploads a valid file,")
	public void the_user_clicks_the_attachment_icon_and_uploads_a_valid_file() {
	    
	    
	}

	@Then("the file should be listed")
	public void the_file_should_be_listed() {
	    
	    
	}

	@Then("the attachment should be accessible for viewing or downloading.")
	public void the_attachment_should_be_accessible_for_viewing_or_downloading() {
	    
	    
	}

	@When("the user clicks on the Resolve button for each AQ one by one")
	public void the_user_clicks_on_the_resolve_button_for_each_aq_one_by_one() {
	    
	    
	}



}
