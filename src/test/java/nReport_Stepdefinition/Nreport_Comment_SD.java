package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import nReport_Action.Nreport_Comment_Action;

public class Nreport_Comment_SD {

	Nreport_Comment_Action Nreport_Comment_Actionobj=new Nreport_Comment_Action();
	
	@Given("a comment is added and reflected in the panel")
	public void a_comment_is_added_and_reflected_in_the_panel() throws InterruptedException, IOException {
		Nreport_Comment_Actionobj.AddComments();
	    
	}

	@Then("the user can edit the comment through the panel")
	public void the_user_can_edit_the_comment_through_the_panel() {
	    
	    
	}

	@Then("the deleted comment is no longer visible in the panel")
	public void the_deleted_comment_is_no_longer_visible_in_the_panel() {
	    
	    
	}
	@Then("Warning message shown correctly")
	public void warning_message_shown_correctly() throws InterruptedException, IOException {
		Nreport_Comment_Actionobj.warningmsg();
		
	}

}
