package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import nReport_Action.Nreport_Table_Action;

public class Nreport_Table_SD {

	Nreport_Table_Action Nreport_Table_Action = new Nreport_Table_Action();
	
	
	@Given("User opens a document with Tables all Tables should be listed in the side panel")
	public void user_opens_a_document_with_tables_all_tables_should_be_listed_in_the_side_panel() throws InterruptedException, IOException {
		Nreport_Table_Action.No_of_Table();
	}

	@When("User clicks a Table in the side panel the corresponding Table in the body should be highlighted")
	public void user_clicks_a_table_in_the_side_panel_the_corresponding_table_in_the_body_should_be_highlighted() throws InterruptedException, IOException {
		Nreport_Table_Action.highlight_Table();
	}

	@Given("In document contains Table citations all citations should be listed in the side panel")
	public void in_document_contains_table_citations_all_citations_should_be_listed_in_the_side_panel() throws InterruptedException {
		Nreport_Table_Action.citationqual_Table();
	}

	@When("User clicks on a Table citation in the side panel the editor should scroll to the corresponding Table citation in the body matter")
	public void user_clicks_on_a_table_citation_in_the_side_panel_the_editor_should_scroll_to_the_corresponding_table_citation_in_the_body_matter() throws InterruptedException {
		Nreport_Table_Action.citaionsclick_Table();
	}

	@When("User modifies a  using the editor the updated Table should reflect in the body matter and side panel")
	public void user_modifies_a_using_the_editor_the_updated_table_should_reflect_in_the_body_matter_and_side_panel() throws InterruptedException {
	   Nreport_Table_Action.addcitation_Table();
	}

	@When("User adds a Table citation for a Table the citation should appear in the Table citation list of the side panel")
	public void user_adds_a_table_citation_for_a_table_the_citation_should_appear_in_the_table_citation_list_of_the_side_panel() throws InterruptedException {
	   Nreport_Table_Action.deleteTablecitation();
	}

	@When("User deletes a Table citation it should no longer appear in the side panel and the body matter")
	public void user_deletes_a_table_citation_it_should_no_longer_appear_in_the_side_panel_and_the_body_matter() {
	   
	}

}
