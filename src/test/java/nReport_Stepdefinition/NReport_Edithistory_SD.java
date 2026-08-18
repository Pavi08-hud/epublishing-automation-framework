package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import nReport_Action.NReport_Edithistory_Action;

public class NReport_Edithistory_SD {
	
	NReport_Edithistory_Action NReport_Edithistory_Actionobj=new NReport_Edithistory_Action();
	
	@Given("Verify that the user has made changes to the content,the timestamp should match the actual edit time")
	public void verify_that_the_user_has_made_changes_to_the_content_the_timestamp_should_match_the_actual_edit_time() throws InterruptedException, IOException {
		NReport_Edithistory_Actionobj.actionfeature();
	}

	@Then("Verify that the user has edited content,the changes should be clearly marked")
	public void verify_that_the_user_has_edited_content_the_changes_should_be_clearly_marked() throws IOException {
		NReport_Edithistory_Actionobj.editedtext();
	}

	@Then("there is an edit shown in the Edit History panel,the user clicks the Reject Change button.")
	public void there_is_an_edit_shown_in_the_edit_history_panel_the_user_clicks_the_reject_change_button() throws IOException {
		NReport_Edithistory_Actionobj.stageowner();
	    
	}

	@Then("the content should reflect the original text.")
	public void the_content_should_reflect_the_original_text() throws IOException, InterruptedException {
		NReport_Edithistory_Actionobj.timestamp();
	    
	}

}
