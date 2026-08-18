package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import nReport_Action.NReport_Equation_Action;

public class NReport_Equation_SD {

	NReport_Equation_Action NReport_Equation_Actionobj=new NReport_Equation_Action();
	
	@Given("the user opens a document with equations all equations should be listed in the side panel")
	public void the_user_opens_a_document_with_equations_all_equations_should_be_listed_in_the_side_panel() throws InterruptedException, IOException {
		NReport_Equation_Actionobj.No_of_equation();
	   
	}

	@When("the user clicks an equation in the side panel the corresponding equation in the body should be highlighted")
	public void the_user_clicks_an_equation_in_the_side_panel_the_corresponding_equation_in_the_body_should_be_highlighted() throws InterruptedException, IOException {
		NReport_Equation_Actionobj.highlight();
	   
	}

	@Given("the document contains equation citations all citations should be listed in the side panel")
	public void the_document_contains_equation_citations_all_citations_should_be_listed_in_the_side_panel() throws InterruptedException {
		
		NReport_Equation_Actionobj.citationqual();
	   
	}

	@When("the user clicks on a citation in the side panel the editor should scroll to the corresponding citation in the body matter")
	public void the_user_clicks_on_a_citation_in_the_side_panel_the_editor_should_scroll_to_the_corresponding_citation_in_the_body_matter() throws InterruptedException {
		NReport_Equation_Actionobj.citaionsclick();
	   
	}

	@When("the user clicks the edit button for an equation in the side panel the equation editor should open with the selected equation loaded")
	public void the_user_clicks_the_edit_button_for_an_equation_in_the_side_panel_the_equation_editor_should_open_with_the_selected_equation_loaded() throws InterruptedException {
		NReport_Equation_Actionobj.Editbutton();
	}

	@When("the user modifies an equation using the editor the updated equation should reflect in the body matter and side panel")
	public void the_user_modifies_an_equation_using_the_editor_the_updated_equation_should_reflect_in_the_body_matter_and_side_panel() throws InterruptedException {
		NReport_Equation_Actionobj.addequationcitation();
	   
	}

	@When("the user adds a citation for an equation the citation should appear in the citation list of the side panel")
	public void the_user_adds_a_citation_for_an_equation_the_citation_should_appear_in_the_citation_list_of_the_side_panel() {
	    
	   
	}

	@When("the user deletes a citation it should no longer appear in the side panel and the body matter")
	public void the_user_deletes_a_citation_it_should_no_longer_appear_in_the_side_panel_and_the_body_matter() throws InterruptedException {
		NReport_Equation_Actionobj.deletefigurecitation();
	   
	}

}
