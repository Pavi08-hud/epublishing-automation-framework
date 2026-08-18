package nReport_Stepdefinition;

import java.io.IOException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import nReport_Action.NReport_Footnote_Action;


public class NReport_Footnote_SD {
		
		NReport_Footnote_Action NReport_Footnote_Actionobj= new NReport_Footnote_Action();
		
		@Given("User opens a document with Footnotes all Footnotes should be listed in the side panel")
		public void user_opens_a_document_with_footnotes_all_footnotes_should_be_listed_in_the_side_panel() throws InterruptedException, IOException {
			NReport_Footnote_Actionobj.No_of_Footnote();
		}

		@When("User clicks a Footnote in the side panel the corresponding Footnote in the body should be highlighted")
		public void user_clicks_a_footnote_in_the_side_panel_the_corresponding_footnote_in_the_body_should_be_highlighted() throws InterruptedException, IOException {
			NReport_Footnote_Actionobj.highlight_Footnote();
		}

		@Given("In document contains Footnote citations all citations should be listed in the side panel")
		public void in_document_contains_footnote_citations_all_citations_should_be_listed_in_the_side_panel() throws InterruptedException, IOException {
			NReport_Footnote_Actionobj.citationqual_Footnote();
		}

		@When("User clicks on a Footnote citation in the side panel the editor should scroll to the corresponding Footnote citation in the body matter")
		public void user_clicks_on_a_footnote_citation_in_the_side_panel_the_editor_should_scroll_to_the_corresponding_footnote_citation_in_the_body_matter() throws InterruptedException {
			NReport_Footnote_Actionobj.citaionsclick_Footnote();

		}

		@When("User modifies a  using the editor the updated Footnote should reflect in the body matter and side panel")
		public void user_modifies_a_using_the_editor_the_updated_footnote_should_reflect_in_the_body_matter_and_side_panel() throws InterruptedException, IOException {
			NReport_Footnote_Actionobj.addcitation_Footnote();

		}

		@When("User adds a Footnote citation for a Footnote the citation should appear in the Footnote citation list of the side panel")
		public void user_adds_a_footnote_citation_for_a_footnote_the_citation_should_appear_in_the_footnote_citation_list_of_the_side_panel() throws InterruptedException {
			NReport_Footnote_Actionobj.deleteFootnotecitation();

		}

		@When("User deletes a Footnote citation it should no longer appear in the side panel and the body matter")
		public void user_deletes_a_footnote_citation_it_should_no_longer_appear_in_the_side_panel_and_the_body_matter() {
		}

}
