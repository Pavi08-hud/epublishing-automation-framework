package nReport_Stepdefinition;


import java.io.IOException;

import io.cucumber.java.en.Given;
import nReport_Action.NReport_contextmenu_Action;

public class NReport_contextmenu_SD {

	NReport_contextmenu_Action NReport_contextmenu_Actionobj= new NReport_contextmenu_Action();

	@Given("Verify that the Link features are working properly")
	public void verify_that_the_link_features_are_working_properly() throws InterruptedException {
		NReport_contextmenu_Actionobj.linkmenu();
	}
	@Given("Verify that the Add Table Citation features are working properly")
	public void verify_that_the_add_table_citation_features_are_working_properly() throws InterruptedException, IOException {
		NReport_contextmenu_Actionobj.tablecitation();
	}
	@Given("Verify that the Add Figure Citation features are working properly")
	public void verify_that_the_add_figure_citation_features_are_working_properly() throws InterruptedException, IOException {
		NReport_contextmenu_Actionobj.figurecitation();
	}

	@Given("Verify that the Add paragraph features are working properly")
	public void verify_that_the_add_paragraph_features_are_working_properly() throws InterruptedException {
		NReport_contextmenu_Actionobj.addparagraph();
	}

}