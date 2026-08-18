package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import nReport_Action.NReport_Figure_Action;

public class NReport_Figure_SD {
	
	NReport_Figure_Action NReport_Figure_Actionobj =new NReport_Figure_Action();

	@Given("the user opens a document with figures all figures should be listed in the side panel")
	public void the_user_opens_a_document_with_figures_all_figures_should_be_listed_in_the_side_panel() throws InterruptedException, IOException {
		NReport_Figure_Actionobj.No_of_figure();
	    
	}

	@When("the user clicks a figure in the side panel the corresponding figure in the body should be highlighted")
	public void the_user_clicks_a_figure_in_the_side_panel_the_corresponding_figure_in_the_body_should_be_highlighted() throws InterruptedException, IOException {
		NReport_Figure_Actionobj.highlight_figure();
	    
	}

	@Given("the document contains figure citations all citations should be listed in the side panel")
	public void the_document_contains_figure_citations_all_citations_should_be_listed_in_the_side_panel() throws InterruptedException {
		
		NReport_Figure_Actionobj.citationqual_figure();
	}

	@When("the user clicks on a figure citation in the side panel the editor should scroll to the corresponding figure citation in the body matter")
	public void the_user_clicks_on_a_figure_citation_in_the_side_panel_the_editor_should_scroll_to_the_corresponding_figure_citation_in_the_body_matter() throws InterruptedException {
		
		NReport_Figure_Actionobj.citaionsclick_figure();
	}

	@When("the user modifies a  using the editor the updated figure should reflect in the body matter and side panel")
	public void the_user_modifies_a_using_the_editor_the_updated_figure_should_reflect_in_the_body_matter_and_side_panel() throws InterruptedException {
//		NReport_Figure_Actionobj.jume_figure();
	    
	}

	@When("the user adds a figure citation for a figure the citation should appear in the figure citation list of the side panel")
	public void the_user_adds_a_figure_citation_for_a_figure_the_citation_should_appear_in_the_figure_citation_list_of_the_side_panel() throws InterruptedException {
		NReport_Figure_Actionobj.addcitation_figure();
	    
	}

	@When("the user deletes a figure citation it should no longer appear in the side panel and the body matter")
	public void the_user_deletes_a_figure_citation_it_should_no_longer_appear_in_the_side_panel_and_the_body_matter() throws InterruptedException {
		NReport_Figure_Actionobj.deletefigurecitation();
	    
	}
}
