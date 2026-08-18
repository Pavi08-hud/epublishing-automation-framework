package nReport_Stepdefinition;

import java.io.IOException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import nReport_Action.NReport_Landing_Action;
import nReport_Utility.NReport_Runner;

public class NReport_Landingpage_SD extends NReport_Runner{

	NReport_Landing_Action NReport_Landing_Actionobj =new NReport_Landing_Action();
	
	@Given("Two Start Proofing buttons are displayed")
	public void two_start_proofing_buttons_are_displayed() throws InterruptedException, IOException {

		NReport_Landing_Actionobj.buttons();
		
	}

	@Given("Both buttons work correctly when clicked")
	public void both_buttons_work_correctly_when_clicked() throws InterruptedException, IOException {

		NReport_Landing_Actionobj.buttonstatus();
	}

	@When("The Help Video link is visible and clickable")
	public void the_help_video_link_is_visible_and_clickable() throws InterruptedException, IOException {
		NReport_Landing_Actionobj.helpvedio();
//		NReport_Landing_Actionobj.verifylinks();
		
	}

	@When("User click the Start Proofing buttons")
	public void user_click_the_start_proofing_buttons() throws InterruptedException, IOException {
		NReport_Landing_Actionobj.startproofing();

	}

}
