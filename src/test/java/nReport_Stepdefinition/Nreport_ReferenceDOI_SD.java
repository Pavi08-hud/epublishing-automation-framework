package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import nReport_Action.Nreport_ReferenceDOI_Action;

public class Nreport_ReferenceDOI_SD {

	Nreport_ReferenceDOI_Action Nreport_ReferenceDOI_Actionobj=new Nreport_ReferenceDOI_Action();
	

	@Given("verify the reference ini")
	public void verify_the_reference_ini() throws InterruptedException, IOException {
		Nreport_ReferenceDOI_Actionobj.ReferenceDOI();
		Nreport_ReferenceDOI_Actionobj.Journal();
	}
	@Then("veify that the reference text for journal")
	public void veify_that_the_reference_text_for_journal() throws InterruptedException, IOException {
		Nreport_ReferenceDOI_Actionobj.referencetext();
		Nreport_ReferenceDOI_Actionobj.Journal();
	}

	@Then("verify that the manual for journal")
	public void verify_that_the_manual_for_journal() throws InterruptedException, IOException {
		Nreport_ReferenceDOI_Actionobj.manualtext();
		Nreport_ReferenceDOI_Actionobj.Journal();
	}
}
