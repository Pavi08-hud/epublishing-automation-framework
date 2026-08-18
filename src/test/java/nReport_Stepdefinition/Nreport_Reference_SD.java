package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import nReport_Action.Nreport_Reference_Action;

public class Nreport_Reference_SD {

	Nreport_Reference_Action Nreport_Reference_Actionobj = new Nreport_Reference_Action();



	@Given("User opens a document with References all References should be listed in the side panel")
	public void user_opens_a_document_with_references_all_references_should_be_listed_in_the_side_panel() throws InterruptedException, IOException {
		Nreport_Reference_Actionobj.No_of_Reference();
	}

	@When("User clicks a Reference in the side panel the corresponding Reference in the body should be highlighted")
	public void user_clicks_a_reference_in_the_side_panel_the_corresponding_reference_in_the_body_should_be_highlighted() throws InterruptedException, IOException {
		Nreport_Reference_Actionobj.highlight_Reference();
	}

	@Given("In document contains Reference citations all citations should be listed in the side panel")
	public void in_document_contains_reference_citations_all_citations_should_be_listed_in_the_side_panel() throws InterruptedException {
		Nreport_Reference_Actionobj.citaionsclick_Reference();
	}

	@When("User clicks on a Reference citation in the side panel the editor should scroll to the corresponding Reference citation in the body matter")
	public void user_clicks_on_a_reference_citation_in_the_side_panel_the_editor_should_scroll_to_the_corresponding_reference_citation_in_the_body_matter() throws InterruptedException {
		Nreport_Reference_Actionobj.addcitation_Reference();
	}

	@When("User modifies a  using the editor the updated Reference should reflect in the body matter and side panel")
	public void user_modifies_a_using_the_editor_the_updated_reference_should_reflect_in_the_body_matter_and_side_panel() throws InterruptedException {
		Nreport_Reference_Actionobj.deleteReferencecitation();
	}

	@When("User adds a Reference citation for a Reference the citation should appear in the Reference citation list of the side panel")
	public void user_adds_a_reference_citation_for_a_reference_the_citation_should_appear_in_the_reference_citation_list_of_the_side_panel() throws InterruptedException {
		Nreport_Reference_Actionobj.DeleteReference();
	}

	@When("User deletes a Reference citation it should no longer appear in the side panel and the body matter")
	public void user_deletes_a_reference_citation_it_should_no_longer_appear_in_the_side_panel_and_the_body_matter() {

	}

}
