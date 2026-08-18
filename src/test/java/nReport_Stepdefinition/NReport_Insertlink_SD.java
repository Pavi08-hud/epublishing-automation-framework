package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import nReport_Action.NReport_Insertlink_Action;

public class NReport_Insertlink_SD {

	NReport_Insertlink_Action NReport_Insertlink_Actionobj=new NReport_Insertlink_Action();

	
	@Given("Verify that the insertURL button is clickable")
	public void verify_that_the_insert_url_button_is_clickable() throws InterruptedException, IOException {
		NReport_Insertlink_Actionobj.insertbutton();
	}

	@Then("The URL field is clickable and close the process in mid of the action.")
	public void the_url_field_is_clickable_and_close_the_process_in_mid_of_the_action() throws InterruptedException, IOException {
//		NReport_Insertlink_Actionobj.insertURLclose();
		
	}

	@Then("Verify that the user can insert the URL")
	public void verify_that_the_user_can_insert_the_url() throws InterruptedException, IOException {
		NReport_Insertlink_Actionobj.insertURL();
		
	}

	@Given("The user does not enter a URL,an error message should be displayed indicating that the URL is required.")
	public void the_user_does_not_enter_a_url_an_error_message_should_be_displayed_indicating_that_the_url_is_required() throws InterruptedException, IOException {
		NReport_Insertlink_Actionobj.urlemptyerror();
	    
	}

	@Then("The user enters an invalid URL,an error message should be displayed indicating that the URL is invalid.")
	public void the_user_enters_an_invalid_url_an_error_message_should_be_displayed_indicating_that_the_url_is_invalid() throws InterruptedException, IOException {
		NReport_Insertlink_Actionobj.urlwrongerror();
	    
	}

	@Then("The user does not enter a Link Name,an error message should be displayed indicating that the Link Name is required.")
	public void the_user_does_not_enter_a_link_name_an_error_message_should_be_displayed_indicating_that_the_link_name_is_required() throws InterruptedException, IOException {
		NReport_Insertlink_Actionobj.textemptyerror();
	    
	}


}
